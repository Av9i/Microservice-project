package com.question.entities;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("question")

public class Question {
    @Id
    private Long id;
    private String question;
    @Column("quizid")
    private Long quizId;
}
