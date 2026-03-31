package com.scotiabank.enrollment.infrastructure.adapter.in.rest.mapper;

import com.scotiabank.enrollment.domain.model.Student;
import com.scotiabank.enrollment.infrastructure.adapter.in.rest.dto.request.CreateStudentRequest;
import com.scotiabank.enrollment.infrastructure.adapter.in.rest.dto.response.StudentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentRestMapper {

    @Mapping(target = "estado", expression = "java(com.scotiabank.enrollment.domain.model.StudentStatus.valueOf(request.getEstado()))")
    Student toDomain(CreateStudentRequest request);

    @Mapping(target = "estado", expression = "java(student.getEstado().name())")
    StudentResponse toResponse(Student student);
}
