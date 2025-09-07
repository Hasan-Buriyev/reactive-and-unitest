package oss.com.react_and_unitest.payload.answer;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnswerDto {
    private Long id;
    private String text;
    private Boolean correct;
}
