package com.scotiabank.enrollment.domain.port.in;

import com.scotiabank.enrollment.domain.model.Student;
import reactor.core.publisher.Flux;

public interface GetActiveStudentsPort {

    Flux<Student> execute();
}
