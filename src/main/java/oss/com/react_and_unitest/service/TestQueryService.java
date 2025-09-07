package oss.com.react_and_unitest.service;

import lombok.RequiredArgsConstructor;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Service;
import oss.com.react_and_unitest.mapper.QaTreeAssembler;
import oss.com.react_and_unitest.payload.dto.QaRow;
import oss.com.react_and_unitest.payload.test.TestDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class TestQueryService {

    private final DatabaseClient db;

    public Mono<TestDto> getTestTree(Long testId) {
        String sql = """
            SELECT
              t.id            AS test_id,
              t.title         AS test_title,
              t.description   AS test_description,
              q.id            AS question_id,
              q.text          AS question_text,
              q.order_no      AS order_no,
              a.id            AS answer_id,
              a.text          AS answer_text,
              a.correct       AS correct
            FROM tests t
            LEFT JOIN questions q ON q.test_id = t.id
            LEFT JOIN answers   a ON a.question_id = q.id
            WHERE t.id = :testId
            ORDER BY q.order_no NULLS LAST, a.id
        """;

        Flux<QaRow> rows = db.sql(sql)
                .bind("testId", testId)
                .map((r, m) -> QaRow.builder()
                        .testId(((Number) r.get("TEST_ID")).longValue())
                        .testTitle((String) r.get("TEST_TITLE"))
                        .testDescription((String) r.get("TEST_DESCRIPTION"))
                        .questionId(r.get("QUESTION_ID") == null ? null : ((Number) r.get("QUESTION_ID")).longValue())
                        .questionText((String) r.get("QUESTION_TEXT"))
                        .orderNo(r.get("ORDER_NO") == null ? null : ((Number) r.get("ORDER_NO")).intValue())
                        .answerId(r.get("ANSWER_ID") == null ? null : ((Number) r.get("ANSWER_ID")).longValue())
                        .answerText((String) r.get("ANSWER_TEXT"))
                        .correct(r.get("CORRECT") == null ? null :
                                (r.get("CORRECT") instanceof Boolean b ? b :
                                        ((Number) r.get("CORRECT")).intValue() == 1))
                        .build())
                .all();

        return rows.collectList()
                .flatMap(list -> QaTreeAssembler.assemble(list)
                        .map(Mono::just).orElseGet(Mono::empty));
    }

}
