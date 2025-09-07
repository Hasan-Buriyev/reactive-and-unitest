package oss.com.react_and_unitest.service;

import org.springframework.stereotype.Service;
import oss.com.react_and_unitest.repository.AnswerRepository;
import oss.com.react_and_unitest.repository.QuestionRepository;
import oss.com.react_and_unitest.repository.TestRepository;

@Service
public class QaService {

    private final QuestionRepository questionRepository;
    private final TestRepository testRepository;
    private final AnswerRepository answerRepository;

    public QaService(QuestionRepository questionRepository, TestRepository testRepository, AnswerRepository answerRepository) {
        this.questionRepository = questionRepository;
        this.testRepository = testRepository;
        this.answerRepository = answerRepository;
    }
}
