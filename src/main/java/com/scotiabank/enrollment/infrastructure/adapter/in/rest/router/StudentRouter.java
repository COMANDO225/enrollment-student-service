package com.scotiabank.enrollment.infrastructure.adapter.in.rest.router;

import com.scotiabank.enrollment.infrastructure.adapter.in.rest.handler.StudentHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.accept;

@Configuration
public class StudentRouter {

    @Bean
    RouterFunction<ServerResponse> studentRoutes(StudentHandler handler) {
        return RouterFunctions.route()
                .POST("/v1/students", accept(MediaType.APPLICATION_JSON), handler::createStudent)
                .GET("/v1/students", accept(MediaType.APPLICATION_JSON), handler::getActiveStudents)
                .build();
    }
}
