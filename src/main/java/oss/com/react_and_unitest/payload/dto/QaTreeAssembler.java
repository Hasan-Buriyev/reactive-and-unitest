package oss.com.react_and_unitest.payload.dto;

import oss.com.react_and_unitest.mapper.QaRowMappers;
import oss.com.react_and_unitest.payload.question.QuestionDto;
import oss.com.react_and_unitest.payload.test.TestDto;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class QaTreeAssembler {
    private QaTreeAssembler() {}

    /** List<QaRow> -> TestDto (questions[] -> answers[]) daraxti */
    public static Optional<TestDto> assemble(List<QaRow> rows) {
        if (rows == null || rows.isEmpty()) return Optional.empty();

        TestDto test = QaRowMappers.toTestDto(rows.get(0));

        Map<Long, QuestionDto> qMap = new LinkedHashMap<>();
        for (QaRow r : rows) {
            if (r.getQuestionId() == null) continue;
            QuestionDto q = qMap.get(r.getQuestionId());
            if (q == null) {
                q = QaRowMappers.toQuestionDto(r);
                qMap.put(q.getId(), q);
            }
            if (r.getAnswerId() != null) {
                q.getAnswers().add(QaRowMappers.toAnswerDto(r));
            }
        }
        test.getQuestions().addAll(qMap.values());
        return Optional.of(test);
    }
}
