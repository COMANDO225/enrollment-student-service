package com.scotiabank.enrollment.domain.exception;

public class StudentAlreadyExistsException extends RuntimeException {

    public StudentAlreadyExistsException(String id) {
        super("No se pudo realizar la grabación: el alumno con ID " + id + " ya existe");
    }
}
