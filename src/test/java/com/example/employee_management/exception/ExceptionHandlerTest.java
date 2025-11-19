package com.example.employee_management.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void testEmployeeNotFound() {

        EmployeeNotFoundException ex = new EmployeeNotFoundException(5L);

        ResponseEntity<?> response = handler.handleEmployeeNotFound(ex, null);

        assertEquals(404, response.getStatusCode().value());

        ErrorResponse body = (ErrorResponse) response.getBody();

        assertNotNull(body);

    }
}
