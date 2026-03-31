package com.scotiabank.enrollment.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class Student {

    private final String id;
    private final String nombre;
    private final String apellido;
    private final StudentStatus estado;
    private final int edad;
}
