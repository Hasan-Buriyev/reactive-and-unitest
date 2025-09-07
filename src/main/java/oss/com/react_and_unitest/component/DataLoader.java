package oss.com.react_and_unitest.component;

import org.springframework.boot.CommandLineRunner;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Component;
import oss.com.react_and_unitest.entity.Answer;
import oss.com.react_and_unitest.entity.Question;
import oss.com.react_and_unitest.repository.AnswerRepository;
import oss.com.react_and_unitest.repository.QuestionRepository;
import reactor.core.publisher.Mono;

import java.util.Objects;

@Component
public class DataLoader implements CommandLineRunner {

    private final DatabaseClient db;                // <— qo'shildi
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;

    public DataLoader(DatabaseClient db, QuestionRepository questionRepository, AnswerRepository answerRepository) {
        this.db = db;
        this.questionRepository = questionRepository;
        this.answerRepository = answerRepository;
    }

    @Override
    public void run(String... args) {

        Long count = questionRepository.count().block();
        if (count == null || count == 0) {
            System.out.println("Database is empty");

            System.out.println("DataLoader started !!!");

            // 1) TEST ni qo'yamiz va ID ni qaytaramiz
            Mono<Long> testIdMono =
                    db.sql("""
                                     INSERT INTO tests (title, description, created_at)
                                     VALUES (:title, :desc, SYSTIMESTAMP)
                                    """)
                            .bind("title", "test")
                            .bind("desc", "desc test")
                            .filter((statement, execute) -> statement.returnGeneratedValues("ID").execute())
                            .map((row, meta) -> ((Number) Objects.requireNonNull(row.get("ID"))).longValue())
                            .one();

            // 2) Shu ID bilan Question va Answer'larni saqlaymiz
            testIdMono
                    .flatMap(testId -> {
                        System.out.println("TestId : " + testId);
                        Question q = Question.builder()
                                .testId(testId)          // MUHIM!
                                .text("question")
                                .orderNo(1)
                                .build();
                        return questionRepository.save(q)
                                .flatMap(savedQ -> {
                                    Answer a = Answer.builder()
                                            .testId(testId)      // MUHIM!
                                            .questionId(savedQ.getId())
                                            .text("answer")
                                            .correct(true)
                                            .build();
                                    return answerRepository.save(a);
                                });
                    })
                    .doOnSuccess(ans -> System.out.println("DataLoader ended !!!  correct : " + ans.getCorrect()))
                    .block();
        }
    }

//    private final AnswerRepository answerRepository;
//    private final QuestionRepository questionRepository;
//    private final TestRepository testRepository;
//
//    public DataLoader(AnswerRepository answerRepository, QuestionRepository questionRepository, TestRepository testRepository) {
//        this.answerRepository = answerRepository;
//        this.questionRepository = questionRepository;
//        this.testRepository = testRepository;
//    }
//
//
//    @Override
//    public void run(String... args) throws Exception {
//
//        System.out.println("DataLoader started !!!");
//        Test test = Test.builder()
//                .title("test")
//                .description("test")
//                .build();
//
//        Mono<Test> save = testRepository.save(test);
//        test = save.block();
//
//        System.out.println("TestId : " + test.getId());
//
//        Question question = Question.builder()
//                .text("question")
//                .orderNo(1)
//                .testId(test.getId())
//                .build();
//        Mono<Question> saveQuestion = questionRepository.save(question);
//        question = saveQuestion.block();
//
//        System.out.println("QuestionId : " + question.getId());
//
//        Answer answer = Answer.builder()
//                .correct(true)
//                .text("answer")
//                .questionId(question.getId())
//                .testId(test.getId())
//                .build();
//        Mono<Answer> saveAnswer = answerRepository.save(answer);
//        answer = saveAnswer.block();
//
//        System.out.println("DataLoader ended !!!  correct : " + answer.getCorrect());
//
//    }
}
