package com.scotiabank.enrollment.infrastructure.adapter.out.persistence.repository;

import com.scotiabank.enrollment.infrastructure.adapter.out.persistence.entity.StudentEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.r2dbc.test.autoconfigure.DataR2dbcTest;
import org.springframework.r2dbc.core.DatabaseClient;
import reactor.test.StepVerifier;

@DataR2dbcTest
class StudentR2dbcRepositoryTest {

    @Autowired
    private StudentR2dbcRepository repository;

    @Autowired
    private DatabaseClient databaseClient;

    @BeforeEach
    void setUp() {
        databaseClient.sql("""
                CREATE TABLE IF NOT EXISTS STUDENTS (
                    id       VARCHAR(26)  PRIMARY KEY,
                    nombre   VARCHAR(100) NOT NULL,
                    apellido VARCHAR(100) NOT NULL,
                    estado   VARCHAR(10)  NOT NULL,
                    edad     INT          NOT NULL
                )
                """)
                .then()
                .block();

        repository.deleteAll().block();
    }

    @Test
    @DisplayName("Should find only active students")
    void shouldFindOnlyActiveStudents() {
        StudentEntity active = StudentEntity.builder()
                .id("01HZEXAMPLE000000000000001")
                .nombre("Juan")
                .apellido("Pérez")
                .estado("ACTIVE")
                .edad(25)
                .build();

        StudentEntity inactive = StudentEntity.builder()
                .id("01HZEXAMPLE000000000000002")
                .nombre("María")
                .apellido("López")
                .estado("INACTIVE")
                .edad(22)
                .build();

        repository.save(active).block();
        repository.save(inactive).block();

        StepVerifier.create(repository.findAllByEstadoActive())
                .expectNextMatches(entity ->
                        entity.getId().equals("01HZEXAMPLE000000000000001")
                                && entity.getEstado().equals("ACTIVE"))
                .verifyComplete();
    }

    @Test
    @DisplayName("Should return empty when no active students")
    void shouldReturnEmptyWhenNoActiveStudents() {
        StudentEntity inactive = StudentEntity.builder()
                .id("01HZEXAMPLE000000000000001")
                .nombre("Juan")
                .apellido("Pérez")
                .estado("INACTIVE")
                .edad(25)
                .build();

        repository.save(inactive).block();

        StepVerifier.create(repository.findAllByEstadoActive())
                .verifyComplete();
    }

    @Test
    @DisplayName("Should confirm existence by ID")
    void shouldConfirmExistenceById() {
        StudentEntity entity = StudentEntity.builder()
                .id("01HZEXAMPLE000000000000001")
                .nombre("Juan")
                .apellido("Pérez")
                .estado("ACTIVE")
                .edad(25)
                .build();

        repository.save(entity).block();

        StepVerifier.create(repository.existsById("01HZEXAMPLE000000000000001"))
                .expectNext(true)
                .verifyComplete();

        StepVerifier.create(repository.existsById("NONEXISTENT"))
                .expectNext(false)
                .verifyComplete();
    }
}
