package com.scotiabank.enrollment.infrastructure.adapter.in.rest.handler;

import com.scotiabank.enrollment.domain.exception.StudentAlreadyExistsException;
import com.scotiabank.enrollment.domain.model.Student;
import com.scotiabank.enrollment.domain.model.StudentStatus;
import com.scotiabank.enrollment.domain.port.in.CreateStudentPort;
import com.scotiabank.enrollment.domain.port.in.GetActiveStudentsPort;
import com.scotiabank.enrollment.infrastructure.adapter.in.rest.dto.request.CreateStudentRequest;
import com.scotiabank.enrollment.infrastructure.adapter.in.rest.dto.response.StudentResponse;
import com.scotiabank.enrollment.infrastructure.adapter.in.rest.mapper.StudentRestMapper;
import com.scotiabank.enrollment.infrastructure.adapter.in.rest.router.StudentRouter;
import com.scotiabank.enrollment.infrastructure.adapter.in.rest.validator.RequestValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@WebFluxTest({StudentRouter.class, StudentHandler.class, GlobalExceptionHandler.class})
class StudentHandlerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private CreateStudentPort createStudentPort;

    @MockitoBean
    private GetActiveStudentsPort getActiveStudentsPort;

    @MockitoBean
    private StudentRestMapper mapper;

    @MockitoBean
    private RequestValidator requestValidator;

    @Test
    @DisplayName("POST /v1/students - Should return 201 Created on success")
    void shouldReturn201WhenStudentCreated() {
        CreateStudentRequest request = CreateStudentRequest.builder()
                .id("01HZEXAMPLE000000000000001")
                .nombre("Juan")
                .apellido("Perez")
                .estado("ACTIVE")
                .edad(25)
                .build();

        Student student = Student.builder()
                .id("01HZEXAMPLE000000000000001")
                .nombre("Juan")
                .apellido("Perez")
                .estado(StudentStatus.ACTIVE)
                .edad(25)
                .build();

        when(requestValidator.validate(any(CreateStudentRequest.class))).thenReturn(Mono.just(request));
        when(mapper.toDomain(any(CreateStudentRequest.class))).thenReturn(student);
        when(createStudentPort.execute(any(Student.class))).thenReturn(Mono.just(student));

        webTestClient.post()
                .uri("/v1/students")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectHeader().exists("Location")
                .expectBody().isEmpty();
    }

    @Test
    @DisplayName("POST /v1/students - Should return 409 Conflict when ID is duplicated")
    void shouldReturn409WhenStudentAlreadyExists() {
        CreateStudentRequest request = CreateStudentRequest.builder()
                .id("01HZEXAMPLE000000000000001")
                .nombre("Juan")
                .apellido("Perez")
                .estado("ACTIVE")
                .edad(25)
                .build();

        Student student = Student.builder()
                .id("01HZEXAMPLE000000000000001")
                .nombre("Juan")
                .apellido("Perez")
                .estado(StudentStatus.ACTIVE)
                .edad(25)
                .build();

        when(requestValidator.validate(any(CreateStudentRequest.class))).thenReturn(Mono.just(request));
        when(mapper.toDomain(any(CreateStudentRequest.class))).thenReturn(student);
        when(createStudentPort.execute(any(Student.class)))
                .thenReturn(Mono.error(new StudentAlreadyExistsException("01HZEXAMPLE000000000000001")));

        webTestClient.post()
                .uri("/v1/students")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                .expectStatus().isEqualTo(409)
                .expectBody()
                .jsonPath("$.code").isEqualTo(409)
                .jsonPath("$.message").isNotEmpty();
    }

    @Test
    @DisplayName("POST /v1/students - Should return 400 Bad Request on validation error")
    void shouldReturn400WhenValidationFails() {
        when(requestValidator.validate(any(CreateStudentRequest.class)))
                .thenReturn(Mono.error(new IllegalArgumentException("nombre: nombre es obligatorio")));

        webTestClient.post()
                .uri("/v1/students")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(CreateStudentRequest.builder()
                        .nombre("")
                        .apellido("")
                        .estado("INVALID")
                        .edad(-1)
                        .build())
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.code").isEqualTo(400)
                .jsonPath("$.message").isNotEmpty();
    }

    @Test
    @DisplayName("GET /v1/students - Should return active students")
    void shouldReturnActiveStudents() {
        Student student = Student.builder()
                .id("01HZEXAMPLE000000000000001")
                .nombre("Juan")
                .apellido("Perez")
                .estado(StudentStatus.ACTIVE)
                .edad(25)
                .build();

        StudentResponse response = StudentResponse.builder()
                .id("01HZEXAMPLE000000000000001")
                .nombre("Juan")
                .apellido("Perez")
                .estado("ACTIVE")
                .edad(25)
                .build();

        when(getActiveStudentsPort.execute()).thenReturn(Flux.just(student));
        when(mapper.toResponse(any(Student.class))).thenReturn(response);

        webTestClient.get()
                .uri("/v1/students")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$[0].id").isEqualTo("01HZEXAMPLE000000000000001")
                .jsonPath("$[0].nombre").isEqualTo("Juan")
                .jsonPath("$[0].estado").isEqualTo("ACTIVE");
    }

    @Test
    @DisplayName("GET /v1/students - Should return empty list when no active students")
    void shouldReturnEmptyListWhenNoActiveStudents() {
        when(getActiveStudentsPort.execute()).thenReturn(Flux.empty());

        webTestClient.get()
                .uri("/v1/students")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$").isArray()
                .jsonPath("$").isEmpty();
    }
}
