package oss.com.react_and_unitest.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import oss.com.react_and_unitest.repository.AnswerRepository;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AnswerService {

    private final AnswerRepository answerRepo;

    /** Berilgan javobni "to'g'ri" qilamiz va shu savoldagi boshqalarini "noto'g'ri" qilamiz */
    @Transactional
    public Mono<Void> markCorrectExclusive(Long answerId) {
        return answerRepo.findQuestionIdByAnswerId(answerId)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Answer topilmadi: " + answerId)))
                .flatMap(qid -> answerRepo.resetCorrectByQuestion(qid).thenReturn(qid))
                .flatMap(qid -> answerRepo.setCorrectById(answerId))
                .then();
    }

    /** Faqat shu javobning "correct" holatini o'rnatish (boshqalariga tegmaydi) */
    @Transactional
    public Mono<Integer> setCorrect(Long answerId, boolean correct) {
        if (correct) {
            return answerRepo.setCorrectById(answerId);
        } else {
            // correct=false holati (numeric 0) — oddiy update
            return answerRepo.findById(answerId)
                    .flatMap(a -> {
                        a.setCorrect(false);
                        return answerRepo.save(a);
                    })
                    .map(saved -> 1);
        }
    }
}
