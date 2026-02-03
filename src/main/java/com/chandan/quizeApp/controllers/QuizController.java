package com.chandan.quizeApp.controllers;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chandan.quizeApp.service.QuizeService;

@RestController
@RequestMapping("/quiz")
public class QuizController {
    
    @Autowired
    QuizeService quizeService;

    @PostMapping("/create")
    public ResponseEntity<String> creatQuiz(@RequestParam String catagery, @RequestParam int numQ, @RequestParam String title) {
        return quizeService.createQuiz(catagery, numQ, title);
    }   
}
