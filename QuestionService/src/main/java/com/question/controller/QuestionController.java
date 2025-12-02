package com.question.controller;

import com.question.entities.Question;
import com.question.repository.QuestionRepo;
import com.question.service.QuestionService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/question")
public class QuestionController {
    private QuestionRepo questionRepo;
    private QuestionService questionService;
    public QuestionController(QuestionRepo questionRepo, QuestionService questionService) {
        this.questionRepo = questionRepo;
        this.questionService = questionService;

    }
    @PostMapping
    public Mono<Question> create(@RequestBody Question question) {
        return questionService.createQuestion(question);
    }

    @GetMapping
    public Flux<Question> getAll()
    {
        return questionService.getQuestions();
    }

    @GetMapping("/{id}")
    public Mono<Question> get(@PathVariable Long id) {
        return questionService.get(id);
    }

    @GetMapping("/quiz/{quizId}")
    public Flux<Question> getAllQuestions(@PathVariable Long quizId)
    {
        return questionService.getAllQuestions(quizId);
    }
}
