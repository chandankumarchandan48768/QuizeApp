package com.chandan.quizeApp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Data
@Table(name = "questions")
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // ← SERIAL match!
    private Integer id;  // ← Wrapper!
    
    private String category;
    private String difficulty;  // ← String 'easy/medium/hard'
    
    @Column(name = "question")  // ← Explicit
    private String question;
    
    @Column(name = "option1")
    private String option1;
    @Column(name = "option2")
    private String option2;
    @Column(name = "option3")
    private String option3;
    @Column(name = "option4")
    private String option4;
    
    @Column(name = "right_answer")
    private String rightAnswer; 

    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

}