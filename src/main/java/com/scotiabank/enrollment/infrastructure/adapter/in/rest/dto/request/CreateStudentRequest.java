package com.scotiabank.enrollment.infrastructure.adapter.in.rest.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateStudentRequest {

    private String id;

    @NotBlank(message = "nombre es obligatorio")
    @Size(max = 100, message = "nombre no debe exceder 100 caracteres")
    private String nombre;

    @NotBlank(message = "apellido es obligatorio")
    @Size(max = 100, message = "apellido no debe exceder 100 caracteres")
    private String apellido;

    @NotBlank(message = "estado es obligatorio")
    @Pattern(regexp = "ACTIVE|INACTIVE", message = "estado debe ser ACTIVE o INACTIVE")
    private String estado;

    @NotNull(message = "edad es obligatoria")
    @Min(value = 0, message = "edad debe ser un número positivo")
    private Integer edad;
}
