package com.scotiabank.enrollment.infrastructure.adapter.out.persistence.mapper;

import com.scotiabank.enrollment.domain.model.Student;
import com.scotiabank.enrollment.infrastructure.adapter.out.persistence.entity.StudentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentPersistenceMapper {

    @Mapping(target = "estado", expression = "java(student.getEstado().name())")
    @Mapping(target = "newEntity", constant = "true")
    StudentEntity toEntity(Student student);

    @Mapping(target = "estado", expression = "java(com.scotiabank.enrollment.domain.model.StudentStatus.valueOf(entity.getEstado()))")
    Student toDomain(StudentEntity entity);
}
