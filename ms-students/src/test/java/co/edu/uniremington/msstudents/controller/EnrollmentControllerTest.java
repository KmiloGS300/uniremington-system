package co.edu.uniremington.msstudents.controller;

import co.edu.uniremington.msstudents.entity.Enrollment;
import co.edu.uniremington.msstudents.service.EnrollmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EnrollmentController.class)
class EnrollmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EnrollmentService service;

    @Test
    void shouldReturnEnrollments() throws Exception {

        Enrollment enrollment = Enrollment.builder()
                .id(1L)
                .studentId(1L)
                .courseId(1L)
                .status("ACTIVE")
                .build();

        when(service.getAllEnrollments())
                .thenReturn(List.of(enrollment));

        mockMvc.perform(get("/enrollments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status")
                        .value("ACTIVE"));
    }

    @Test
    void shouldEnrollStudent() throws Exception {

        Enrollment enrollment = Enrollment.builder()
                .id(1L)
                .studentId(1L)
                .courseId(1L)
                .status("ACTIVE")
                .build();

        when(service.enrollStudent(1L, 1L))
                .thenReturn(enrollment);

        mockMvc.perform(
                        post("/enrollments/student/1/course/1")
                )
                .andExpect(status().isOk());
    }

    @Test
    void shouldCancelEnrollment() throws Exception {

        Enrollment enrollment = Enrollment.builder()
                .id(1L)
                .studentId(1L)
                .courseId(1L)
                .status("CANCELLED")
                .build();

        when(service.cancelEnrollment(1L))
                .thenReturn(enrollment);

        mockMvc.perform(
                        put("/enrollments/cancel/1")
                )
                .andExpect(status().isOk());
    }
}