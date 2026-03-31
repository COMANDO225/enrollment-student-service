package com.scotiabank.enrollment.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class StudentTest {

    @Test
    @DisplayName("Should build Student with all fields correctly")
    void shouldBuildStudentWithAllFields() {
        Student student = Student.builder()
                .id("01HZEXAMPLE000000000000001")
                .nombre("Juan")
                .apellido("Pérez")
                .estado(StudentStatus.ACTIVE)
                .edad(25)
                .build();

        assertAll(
                () -> assertEquals("01HZEXAMPLE000000000000001", student.getId()),
                () -> assertEquals("Juan", student.getNombre()),
                () -> assertEquals("Pérez", student.getApellido()),
                () -> assertEquals(StudentStatus.ACTIVE, student.getEstado()),
                () -> assertEquals(25, student.getEdad())
        );
    }

    @Test
    @DisplayName("StudentStatus should have exactly ACTIVE and INACTIVE values")
    void shouldHaveCorrectStatusValues() {
        StudentStatus[] values = StudentStatus.values();

        assertAll(
                () -> assertEquals(2, values.length),
                () -> assertNotNull(StudentStatus.valueOf("ACTIVE")),
                () -> assertNotNull(StudentStatus.valueOf("INACTIVE"))
        );
    }
}
