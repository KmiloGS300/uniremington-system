package co.edu.uniremington.msstudents.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    @Test
    void shouldHandleRuntimeException() {

        RuntimeException ex =
                new RuntimeException(
                        "Student not found"
                );

        ResponseEntity<?> response =
                handler.handleRuntimeException(ex);

        assertEquals(
                404,
                response.getStatusCode().value()
        );

        Map<?, ?> body =
                (Map<?, ?>) response.getBody();

        assertEquals(
                "Student not found",
                body.get("message")
        );
    }
}