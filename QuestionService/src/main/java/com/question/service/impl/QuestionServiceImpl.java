package com.question.service.impl;

import com.question.entities.Question;
import com.question.repository.QuestionRepo;
import com.question.service.QuestionService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
@Service

public class QuestionServiceImpl implements QuestionService {
    private final  QuestionRepo questionRepo;
    public QuestionServiceImpl(QuestionRepo questionRepo) {
        this.questionRepo = questionRepo;
    }
    @Override
    public Mono<Question> createQuestion(Question question) {
        return questionRepo.save(question);
    }

    @Override
    public Flux<Question> getQuestions() {
        return questionRepo.findAll();
    }

    @Override
    public Mono<Question>get(Long id) {
        return questionRepo.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Question not found")));
    }
    @Override
    public Flux<Question> getAllQuestions(Long quizid) {
        return questionRepo.findByQuizId(quizid);
    }
}
