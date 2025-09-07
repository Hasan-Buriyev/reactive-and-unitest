package oss.com.react_and_unitest.service;

import lombok.RequiredArgsConstructor;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import oss.com.react_and_unitest.entity.Answer;
import oss.com.react_and_unitest.payload.question.QuestionCreateRequest;
import oss.com.react_and_unitest.payload.test.TestCreateRequest;
import oss.com.react_and_unitest.payload.test.TestDto;
import oss.com.react_and_unitest.repository.AnswerRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuples;

@Service
@RequiredArgsConstructor
public class TestCommandService {

    private final DatabaseClient db;
    private final AnswerRepository answerRepo;
    private final TestQueryService queryService; // qaytishda daraxtni ko'rsatamiz

    @Transactional
    public Mono<TestDto> createTestWithQA(TestCreateRequest req) {
        // 1) Test yaratish va ID qaytarish
        Mono<Long> testIdMono = db.sql("""
                 INSERT INTO tests (title, description, created_at)
                 VALUES (:title, :desc, SYSTIMESTAMP)
                """)
                .bind("title", req.getTitle())
                .bind("desc", req.getDescription())
                .filter((st, ex) -> st.returnGeneratedValues("ID").execute())
                .map((row, m) -> ((Number) row.get("ID")).longValue())
                .one();

        // 2) Savollarni ketma-ket kiritish (har biridan ID olish), keyin javoblarini kiritish
        return testIdMono.flatMap(testId -> {
            if (req.getQuestions() == null || req.getQuestions().isEmpty()) {
                // Savol yo'q bo'lsa, faqat test qaytaramiz
                return queryService.getTestTree(testId);
            }

            return Flux.fromIterable(req.getQuestions())
                    .concatMap(q -> db.sql("""
                        INSERT INTO questions (test_id, text, order_no)
                        VALUES (:tid, :text, :ord)
                       """)
                            .bind("tid", testId)
                            .bind("text", q.getText())
                            .bind("ord", q.getOrderNo())
                            .filter((st, ex) -> st.returnGeneratedValues("ID").execute())
                            .map((row, m) -> Tuples.of(((Number) row.get("ID")).longValue(), q))
                            .one()
                            .flatMap(tuple -> {
                                Long qId = tuple.getT1();
                                QuestionCreateRequest qReq = tuple.getT2();
                                if (qReq.getAnswers() == null || qReq.getAnswers().isEmpty()) {
                                    return Mono.empty();
                                }
                                // Javoblarni kiritish (ReactiveCrudRepository orqali)
                                return Flux.fromIterable(qReq.getAnswers())
                                        .map(a -> Answer.builder()
                                                .testId(testId)
                                                .questionId(qId)
                                                .text(a.getText())
                                                .correct(Boolean.TRUE.equals(a.getCorrect()))
                                                .createdAt(java.time.LocalDateTime.now())
                                                .build())
                                        .as(answerRepo::saveAll)
                                        .then();
                            })
                    )
                    .then(queryService.getTestTree(testId));
        });
    }
}
