package com.scotiabank.enrollment.infrastructure.adapter.out.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("STUDENTS")
public class StudentEntity implements Persistable<String> {

    @Id
    private String id;
    private String nombre;
    private String apellido;
    private String estado;
    private int edad;

    @Transient
    @Builder.Default
    private boolean newEntity = true;

    @Override
    @Transient
    public boolean isNew() {
        return newEntity;
    }
}
