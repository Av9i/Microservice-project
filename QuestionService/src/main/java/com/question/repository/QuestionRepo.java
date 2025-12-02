package com.question.repository;

import com.question.entities.Question;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface QuestionRepo extends ReactiveCrudRepository<Question,Long> {
    Flux<Question> findByQuizId(Long quizId);
}
