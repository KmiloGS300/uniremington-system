package co.edu.uniremington.mscourses.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    @Test
    void shouldHandleNoSlotsAvailableException() {

        NoSlotsAvailableException ex =
                new NoSlotsAvailableException(
                        "No slots available"
                );

        ResponseEntity<?> response =
                handler.handleNoSlotsAvailable(ex);

        assertEquals(
                409,
                response.getStatusCode().value()
        );

        Map<?, ?> body =
                (Map<?, ?>) response.getBody();

        assertEquals(
                "No slots available",
                body.get("message")
        );
    }

    @Test
    void shouldHandleRuntimeException() {

        RuntimeException ex =
                new RuntimeException("Course not found");

        ResponseEntity<?> response =
                handler.handleRuntimeException(ex);

        assertEquals(
                404,
                response.getStatusCode().value()
        );
    }
}