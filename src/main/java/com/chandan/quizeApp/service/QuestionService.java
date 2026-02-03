package com.chandan.quizeApp.service;

import java.util.ArrayList;
import java.util.List;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.chandan.quizeApp.DAO.QuestionDAO;
import com.chandan.quizeApp.model.Question;

@Service
public class QuestionService {

    @Autowired
    QuestionDAO questionDAO;

    public ResponseEntity<List<Question>>getAllQuestions() {
        try {
            return new ResponseEntity<>(questionDAO.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.fillInStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(questionDAO.findByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            e.fillInStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        questionDAO.save(question);
        return new ResponseEntity<>("Question added successfully!", HttpStatus.CREATED);
    }

    public ResponseEntity<Question>updateQuestion(Integer id, Question questionDetails) {
        Optional<Question> existing = questionDAO.findById(id);
        if (existing.isPresent()) {
            Question question = existing.get();
            question.setCategory(questionDetails.getCategory());
            question.setDifficulty(questionDetails.getDifficulty());
            question.setQuestion(questionDetails.getQuestion());
            question.setOption1(questionDetails.getOption1());
            question.setOption2(questionDetails.getOption2());
            question.setOption3(questionDetails.getOption3());
            question.setOption4(questionDetails.getOption4());
            question.setRightAnswer(questionDetails.getRightAnswer());
            questionDAO.save(question);
            return new ResponseEntity<>(question, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    public void deleteQuestion(Integer id) {
        questionDAO.deleteById(id);
    }
    
}

