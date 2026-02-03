package com.chandan.quizeApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.chandan.quizeApp.DAO.QuestionDAO;
import com.chandan.quizeApp.DAO.QuizeDAO;
import com.chandan.quizeApp.model.Question;
import com.chandan.quizeApp.model.Quiz;

@Service
public class QuizeService {
    
    @Autowired
    QuizeDAO quizeDAO;

    @Autowired
    QuestionDAO questionDAO;

    public ResponseEntity<String> createQuiz(String catagery, int numQ, String title) {
        
        List<Question> questions = questionDAO.findRandomQuestionsByCategory(catagery, numQ);
        
        if (questions.isEmpty()) {
        return ResponseEntity.badRequest().body("No questions for: " + catagery);
    }

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        
        quiz.setQuestions(questions);
        quizeDAO.save(quiz);
        return ResponseEntity.ok("Quiz created successfully");
        
    }

    
}
