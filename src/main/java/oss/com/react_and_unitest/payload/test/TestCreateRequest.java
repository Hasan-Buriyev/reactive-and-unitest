package oss.com.react_and_unitest.payload.test;

import lombok.*;
import oss.com.react_and_unitest.payload.question.QuestionCreateRequest;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestCreateRequest {
    private String title;
    private String description;
    private List<QuestionCreateRequest> questions;
}
