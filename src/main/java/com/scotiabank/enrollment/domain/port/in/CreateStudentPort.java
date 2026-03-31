package com.scotiabank.enrollment.domain.port.in;

import com.scotiabank.enrollment.domain.model.Student;
import reactor.core.publisher.Mono;

public interface CreateStudentPort {

    Mono<Student> execute(Student student);
}
