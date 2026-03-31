package com.scotiabank.enrollment.domain.port.out;

import com.scotiabank.enrollment.domain.model.Student;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface StudentPersistencePort {

    Mono<Student> save(Student student);

    Mono<Boolean> existsById(String id);

    Flux<Student> findAllActive();
}
