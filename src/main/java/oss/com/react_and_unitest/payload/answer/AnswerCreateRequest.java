package oss.com.react_and_unitest.payload.answer;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnswerCreateRequest {
    private String text;
    private Boolean correct; // null bo'lsa false deb qabul qilamiz
}
