package com.scotiabank.enrollment.infrastructure.adapter.out.persistence;

import com.scotiabank.enrollment.domain.model.Student;
import com.scotiabank.enrollment.domain.model.StudentStatus;
import com.scotiabank.enrollment.infrastructure.adapter.out.persistence.entity.StudentEntity;
import com.scotiabank.enrollment.infrastructure.adapter.out.persistence.mapper.StudentPersistenceMapper;
import com.scotiabank.enrollment.infrastructure.adapter.out.persistence.repository.StudentR2dbcRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentPersistenceAdapterTest {

    @Mock
    private StudentR2dbcRepository repository;

    @Mock
    private StudentPersistenceMapper mapper;

    @InjectMocks
    private StudentPersistenceAdapter adapter;

    private final Student student = Student.builder()
            .id("01HZEXAMPLE000000000000001")
            .nombre("Juan")
            .apellido("Pérez")
            .estado(StudentStatus.ACTIVE)
            .edad(25)
            .build();

    private final StudentEntity entity = StudentEntity.builder()
            .id("01HZEXAMPLE000000000000001")
            .nombre("Juan")
            .apellido("Pérez")
            .estado("ACTIVE")
            .edad(25)
            .build();

    @Test
    @DisplayName("Should save and return student mapped back to domain")
    void shouldSaveStudent() {
        when(mapper.toEntity(student)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(Mono.just(entity));
        when(mapper.toDomain(entity)).thenReturn(student);

        StepVerifier.create(adapter.save(student))
                .expectNext(student)
                .verifyComplete();

        verify(mapper).toEntity(student);
        verify(repository).save(entity);
        verify(mapper).toDomain(entity);
    }

    @Test
    @DisplayName("Should delegate existsById to repository")
    void shouldCheckExistsById() {
        when(repository.existsById("01HZEXAMPLE000000000000001")).thenReturn(Mono.just(true));

        StepVerifier.create(adapter.existsById("01HZEXAMPLE000000000000001"))
                .expectNext(true)
                .verifyComplete();
    }

    @Test
    @DisplayName("Should return active students mapped to domain")
    void shouldReturnActiveStudentsMappedToDomain() {
        when(repository.findAllByEstadoActive()).thenReturn(Flux.just(entity));
        when(mapper.toDomain(any(StudentEntity.class))).thenReturn(student);

        StepVerifier.create(adapter.findAllActive())
                .expectNext(student)
                .verifyComplete();

        verify(mapper).toDomain(entity);
    }
}
