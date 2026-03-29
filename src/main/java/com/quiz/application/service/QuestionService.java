package com.quiz.application.service;

import com.quiz.application.model.Question;
import com.quiz.application.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    QuestionRepository questionRepository;

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    public List<Question> getQuestionsByCategory(String category) {
        return questionRepository.findByCategory(category);

    }

    public String addQuestion(Question question) {
        questionRepository.save(question);
        return "success";
    }

    public String checkAnswer(Integer id, String userAnswer) {

        Question question = questionRepository.findById(id).orElse(null);

        if (question == null) {
            return "Question not found";
        }

        if (question.getRightAnswer().equalsIgnoreCase(userAnswer)) {
            return "✅ Correct Answer!";
        } else {
            return "❌ Wrong Answer! Correct answer is: " + question.getRightAnswer();
        }
    }
}
