package oss.com.react_and_unitest.payload.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QaRow {
    private Long testId;
    private String testTitle;
    private String testDescription;

    private Long questionId;
    private String questionText;
    private Integer orderNo;

    private Long answerId;
    private String answerText;
    private Boolean correct;
}
