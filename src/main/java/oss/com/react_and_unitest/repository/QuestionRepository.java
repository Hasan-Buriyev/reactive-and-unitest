package oss.com.react_and_unitest.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import oss.com.react_and_unitest.entity.Question;
import oss.com.react_and_unitest.entity.Test;

@Repository
public interface QuestionRepository extends ReactiveCrudRepository<Question, Long> {
}
