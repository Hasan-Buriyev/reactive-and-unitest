package oss.com.react_and_unitest.repository;

import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import oss.com.react_and_unitest.entity.Answer;
import oss.com.react_and_unitest.payload.answer.AnswerView;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface AnswerRepository extends ReactiveCrudRepository<Answer, Long> {

    @Query("""
              SELECT a.id   AS answerId,
                     a.text AS answerText,
                     a.correct AS correct,
                     q.id   AS questionId,
                     q.text AS questionText
              FROM answers a
              JOIN questions q ON q.id = a.question_id
              WHERE q.test_id = :testId
              ORDER BY a.id
            """)
    Flux<AnswerView> findAnswerViewsByTestId(@Param("testId") Long testId);


    @Modifying
    @Query("UPDATE answers SET correct = :correct WHERE id = :id")
    Mono<Integer> markCorrect(@Param("id") Long id, @Param("correct") Boolean correct);

    @Modifying
    @Query("DELETE FROM answers WHERE question_id = :qid")
    Mono<Integer> deleteByQuestion(@Param("qid") Long questionId);

    @Query("SELECT question_id FROM answers WHERE id = :id")
    Mono<Long> findQuestionIdByAnswerId(Long id);

    @Modifying
    @Query("UPDATE answers SET correct = 0 WHERE question_id = :qid")
    Mono<Integer> resetCorrectByQuestion(Long qid);

    @Modifying
    @Query("UPDATE answers SET correct = 1 WHERE id = :id")
    Mono<Integer> setCorrectById(Long id);

}
