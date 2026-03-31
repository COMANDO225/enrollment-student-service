package com.scotiabank.enrollment.application.usecase;

import com.scotiabank.enrollment.domain.model.Student;
import com.scotiabank.enrollment.domain.port.in.GetActiveStudentsPort;
import com.scotiabank.enrollment.domain.port.out.StudentPersistencePort;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;

@RequiredArgsConstructor
public class GetActiveStudentsUseCase implements GetActiveStudentsPort {

    private final StudentPersistencePort persistencePort;

    @Override
    public Flux<Student> execute() {
        return persistencePort.findAllActive();
    }
}
