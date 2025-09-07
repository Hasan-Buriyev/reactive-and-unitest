package oss.com.react_and_unitest.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "answers")
public class Answer {
    @Id
    private Long id;

    @Column("test_id")
    private Long testId;           // FK -> tests.id

    @Column("question_id")
    private Long questionId;       // FK -> questions.id

    @Column("text")
    private String text;

    @Column("correct")
    private Boolean correct;

    @Column("created_at")
    private LocalDateTime createdAt;
}
