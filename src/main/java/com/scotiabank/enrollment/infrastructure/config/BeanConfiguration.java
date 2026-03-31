package com.scotiabank.enrollment.infrastructure.config;

import com.scotiabank.enrollment.application.usecase.CreateStudentUseCase;
import com.scotiabank.enrollment.application.usecase.GetActiveStudentsUseCase;
import com.scotiabank.enrollment.domain.port.in.CreateStudentPort;
import com.scotiabank.enrollment.domain.port.in.GetActiveStudentsPort;
import com.scotiabank.enrollment.domain.port.out.IdGenerator;
import com.scotiabank.enrollment.domain.port.out.StudentPersistencePort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    CreateStudentPort createStudentPort(StudentPersistencePort persistencePort, IdGenerator idGenerator) {
        return new CreateStudentUseCase(persistencePort, idGenerator);
    }

    @Bean
    GetActiveStudentsPort getActiveStudentsPort(StudentPersistencePort persistencePort) {
        return new GetActiveStudentsUseCase(persistencePort);
    }
}
