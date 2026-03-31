package com.scotiabank.enrollment.application.usecase;

import com.scotiabank.enrollment.domain.model.Student;
import com.scotiabank.enrollment.domain.model.StudentStatus;
import com.scotiabank.enrollment.domain.port.out.StudentPersistencePort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetActiveStudentsUseCaseTest {

    @Mock
    private StudentPersistencePort persistencePort;

    @InjectMocks
    private GetActiveStudentsUseCase getActiveStudentsUseCase;

    @Test
    @DisplayName("Should return all active students")
    void shouldReturnAllActiveStudents() {
        Student student1 = Student.builder()
                .id("01HZEXAMPLE000000000000001")
                .nombre("Juan")
                .apellido("Pérez")
                .estado(StudentStatus.ACTIVE)
                .edad(25)
                .build();

        Student student2 = Student.builder()
                .id("01HZEXAMPLE000000000000002")
                .nombre("María")
                .apellido("López")
                .estado(StudentStatus.ACTIVE)
                .edad(22)
                .build();

        when(persistencePort.findAllActive()).thenReturn(Flux.just(student1, student2));

        StepVerifier.create(getActiveStudentsUseCase.execute())
                .expectNext(student1)
                .expectNext(student2)
                .verifyComplete();
    }

    @Test
    @DisplayName("Should return empty flux when no active students exist")
    void shouldReturnEmptyWhenNoActiveStudents() {
        when(persistencePort.findAllActive()).thenReturn(Flux.empty());

        StepVerifier.create(getActiveStudentsUseCase.execute())
                .verifyComplete();
    }
}
