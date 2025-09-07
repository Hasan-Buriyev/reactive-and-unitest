package oss.com.react_and_unitest.payload.test;

import lombok.*;
import oss.com.react_and_unitest.payload.question.QuestionDto;

import java.util.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestDto {
    private Long id;
    private String title;
    private String description;
    @Builder.Default
    private List<QuestionDto> questions = new ArrayList<>();
}
