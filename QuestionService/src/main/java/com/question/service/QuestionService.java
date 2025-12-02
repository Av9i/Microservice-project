package com.question.service;

import com.question.entities.Question;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface QuestionService {
    Mono<Question> createQuestion(Question question);
    Flux<Question>  getQuestions();
    Mono<Question> get(Long id);
    Flux<Question>  getAllQuestions(Long quizId);
}
