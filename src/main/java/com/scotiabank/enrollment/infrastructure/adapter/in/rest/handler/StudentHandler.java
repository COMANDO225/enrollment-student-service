package com.scotiabank.enrollment.infrastructure.adapter.in.rest.handler;

import com.scotiabank.enrollment.domain.model.Student;
import com.scotiabank.enrollment.domain.port.in.CreateStudentPort;
import com.scotiabank.enrollment.domain.port.in.GetActiveStudentsPort;
import com.scotiabank.enrollment.infrastructure.adapter.in.rest.dto.request.CreateStudentRequest;
import com.scotiabank.enrollment.infrastructure.adapter.in.rest.dto.response.StudentResponse;
import com.scotiabank.enrollment.infrastructure.adapter.in.rest.mapper.StudentRestMapper;
import com.scotiabank.enrollment.infrastructure.adapter.in.rest.validator.RequestValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.net.URI;

@Component
@RequiredArgsConstructor
public class StudentHandler {

    private final CreateStudentPort createStudentPort;
    private final GetActiveStudentsPort getActiveStudentsPort;
    private final StudentRestMapper mapper;
    private final RequestValidator requestValidator;

    public Mono<ServerResponse> createStudent(ServerRequest request) {
        return request.bodyToMono(CreateStudentRequest.class)
                .flatMap(requestValidator::validate)
                .map(mapper::toDomain)
                .flatMap(createStudentPort::execute)
                .flatMap(this::buildCreatedResponse);
    }

    public Mono<ServerResponse> getActiveStudents(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getActiveStudentsPort.execute().map(mapper::toResponse), StudentResponse.class);
    }

    private Mono<ServerResponse> buildCreatedResponse(Student student) {
        return ServerResponse.created(URI.create("/v1/students/" + student.getId())).build();
    }
}
