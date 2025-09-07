package oss.com.react_and_unitest.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
//@Entity
@Table(name = "questions")
public class Question {

    @Id
    private Long id;

    @Column("test_id")
    private Long testId;           // FK -> tests.id

    @Column("text")
    private String text;

    @Column("order_no")
    private Integer orderNo;

}
