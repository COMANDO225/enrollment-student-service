package com.scotiabank.enrollment.application.usecase;

import com.scotiabank.enrollment.domain.exception.StudentAlreadyExistsException;
import com.scotiabank.enrollment.domain.model.Student;
import com.scotiabank.enrollment.domain.model.StudentStatus;
import com.scotiabank.enrollment.domain.port.out.IdGenerator;
import com.scotiabank.enrollment.domain.port.out.StudentPersistencePort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateStudentUseCaseTest {

    @Mock
    private StudentPersistencePort persistencePort;

    @Mock
    private IdGenerator idGenerator;

    @InjectMocks
    private CreateStudentUseCase createStudentUseCase;

    private final Student student = Student.builder()
            .id("01HZEXAMPLE000000000000001")
            .nombre("Juan")
            .apellido("Perez")
            .estado(StudentStatus.ACTIVE)
            .edad(25)
            .build();

    @Test
    @DisplayName("Should save and return student when ID does not exist")
    void shouldSaveStudentWhenIdDoesNotExist() {
        when(persistencePort.existsById(student.getId())).thenReturn(Mono.just(false));
        when(persistencePort.save(student)).thenReturn(Mono.just(student));

        StepVerifier.create(createStudentUseCase.execute(student))
                .expectNext(student)
                .verifyComplete();

        verify(persistencePort).save(student);
    }

    @Test
    @DisplayName("Should throw StudentAlreadyExistsException when ID is duplicated")
    void shouldThrowExceptionWhenIdIsDuplicated() {
        when(persistencePort.existsById(student.getId())).thenReturn(Mono.just(true));

        StepVerifier.create(createStudentUseCase.execute(student))
                .expectError(StudentAlreadyExistsException.class)
                .verify();

        verify(persistencePort, never()).save(any());
    }

    @Test
    @DisplayName("Should generate ID when student has no ID")
    void shouldGenerateIdWhenStudentHasNoId() {
        Student studentWithoutId = Student.builder()
                .nombre("Maria")
                .apellido("Lopez")
                .estado(StudentStatus.ACTIVE)
                .edad(22)
                .build();

        when(idGenerator.generate()).thenReturn("01GENERATED0000000000000001");
        when(persistencePort.existsById("01GENERATED0000000000000001")).thenReturn(Mono.just(false));
        when(persistencePort.save(any(Student.class))).thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));

        StepVerifier.create(createStudentUseCase.execute(studentWithoutId))
                .expectNextMatches(s -> "01GENERATED0000000000000001".equals(s.getId()))
                .verifyComplete();

        verify(idGenerator).generate();
    }
}
