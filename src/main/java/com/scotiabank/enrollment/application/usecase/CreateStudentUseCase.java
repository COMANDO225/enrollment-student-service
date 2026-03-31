package com.scotiabank.enrollment.application.usecase;

import com.scotiabank.enrollment.domain.exception.StudentAlreadyExistsException;
import com.scotiabank.enrollment.domain.model.Student;
import com.scotiabank.enrollment.domain.port.in.CreateStudentPort;
import com.scotiabank.enrollment.domain.port.out.IdGenerator;
import com.scotiabank.enrollment.domain.port.out.StudentPersistencePort;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class CreateStudentUseCase implements CreateStudentPort {

    private final StudentPersistencePort persistencePort;
    private final IdGenerator idGenerator;

    @Override
    public Mono<Student> execute(Student student) {
        Student resolved = assignIdIfAbsent(student);
        return persistencePort.existsById(resolved.getId())
                .flatMap(exists -> exists
                        ? Mono.error(new StudentAlreadyExistsException(resolved.getId()))
                        : persistencePort.save(resolved));
    }

    private Student assignIdIfAbsent(Student student) {
        if (student.getId() != null && !student.getId().isBlank()) {
            return student;
        }
        return Student.builder()
                .id(idGenerator.generate())
                .nombre(student.getNombre())
                .apellido(student.getApellido())
                .estado(student.getEstado())
                .edad(student.getEdad())
                .build();
    }
}
