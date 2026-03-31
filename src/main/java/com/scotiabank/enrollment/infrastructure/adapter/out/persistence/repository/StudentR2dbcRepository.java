package com.scotiabank.enrollment.infrastructure.adapter.out.persistence.repository;

import com.scotiabank.enrollment.infrastructure.adapter.out.persistence.entity.StudentEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface StudentR2dbcRepository extends ReactiveCrudRepository<StudentEntity, String> {

    @Query("SELECT * FROM STUDENTS WHERE estado = 'ACTIVE'")
    Flux<StudentEntity> findAllByEstadoActive();
}
