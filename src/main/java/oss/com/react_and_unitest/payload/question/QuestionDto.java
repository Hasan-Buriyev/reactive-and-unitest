package oss.com.react_and_unitest.payload.question;

import lombok.*;
import oss.com.react_and_unitest.payload.answer.AnswerDto;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionDto {
    private Long id;
    private String text;
    private Integer orderNo;
    @Builder.Default
    private List<AnswerDto> answers = new ArrayList<>();
}
