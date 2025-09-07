package oss.com.react_and_unitest.payload.question;

import lombok.*;
import oss.com.react_and_unitest.payload.answer.AnswerCreateRequest;

import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class QuestionCreateRequest {
    private String text;
    private Integer orderNo;
    private List<AnswerCreateRequest> answers;
}
