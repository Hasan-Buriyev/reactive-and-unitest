package oss.com.react_and_unitest.payload.answer;

public interface AnswerView {
    Long getAnswerId();

    String getAnswerText();

    Boolean getCorrect();

    Long getQuestionId();

    String getQuestionText();
}
