package com.scotiabank.enrollment.infrastructure.adapter.out.persistence;

import com.scotiabank.enrollment.domain.model.Student;
import com.scotiabank.enrollment.domain.port.out.StudentPersistencePort;
import com.scotiabank.enrollment.infrastructure.adapter.out.persistence.mapper.StudentPersistenceMapper;
import com.scotiabank.enrollment.infrastructure.adapter.out.persistence.repository.StudentR2dbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class StudentPersistenceAdapter implements StudentPersistencePort {

    private final StudentR2dbcRepository repository;
    private final StudentPersistenceMapper mapper;

    @Override
    public Mono<Student> save(Student student) {
        return repository.save(mapper.toEntity(student))
                .map(mapper::toDomain);
    }

    @Override
    public Mono<Boolean> existsById(String id) {
        return repository.existsById(id);
    }

    @Override
    public Flux<Student> findAllActive() {
        return repository.findAllByEstadoActive()
                .map(mapper::toDomain);
    }
}
