package oss.com.react_and_unitest.mapper;

import oss.com.react_and_unitest.payload.answer.AnswerDto;
import oss.com.react_and_unitest.payload.dto.QaRow;
import oss.com.react_and_unitest.payload.question.QuestionDto;
import oss.com.react_and_unitest.payload.test.TestDto;

public final class QaRowMappers {
    private QaRowMappers() {}

    public static AnswerDto toAnswerDto(QaRow r) {
        return AnswerDto.builder()
                .id(r.getAnswerId())
                .text(r.getAnswerText())
                .correct(r.getCorrect())
                .build();
    }

    public static QuestionDto toQuestionDto(QaRow r) {
        return QuestionDto.builder()
                .id(r.getQuestionId())
                .text(r.getQuestionText())
                .orderNo(r.getOrderNo())
                .build();
    }

    public static TestDto toTestDto(QaRow r) {
        return TestDto.builder()
                .id(r.getTestId())
                .title(r.getTestTitle())
                .description(r.getTestDescription())
                .build();
    }
}