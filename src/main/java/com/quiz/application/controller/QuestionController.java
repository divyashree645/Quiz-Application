package com.quiz.application.controller;

import com.quiz.application.model.Question;
import com.quiz.application.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/questions")
public class QuestionController {

@Autowired
    QuestionService questionService;

    @GetMapping ("/allquestions")
    public List<Question> getAllQuestions(){
        return questionService.getAllQuestions();
    }

@GetMapping("/category/{category}")
    public List<Question> getQuestionsByCategory(@PathVariable String category){
    return questionService.getQuestionsByCategory(category);
    }

@PostMapping("/add")
    public String addQuestion(@RequestBody Question question){
        return questionService.addQuestion(question);
    }

    @PostMapping("/check")
    public String checkAnswer(@RequestBody Map<String, String> data) {

        Integer id = Integer.parseInt(data.get("id"));
        String userAnswer = data.get("userAnswer");

        return questionService.checkAnswer(id, userAnswer);
    }
}
