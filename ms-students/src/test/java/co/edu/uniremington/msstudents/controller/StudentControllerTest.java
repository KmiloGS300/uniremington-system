package co.edu.uniremington.msstudents.controller;

import co.edu.uniremington.msstudents.dto.CourseDTO;
import co.edu.uniremington.msstudents.dto.StudentResponseDTO;
import co.edu.uniremington.msstudents.entity.Student;
import co.edu.uniremington.msstudents.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService service;

    @Test
    void shouldReturnStudents() throws Exception {

        Student student = Student.builder()
                .id(1L)
                .name("Camilo")
                .email("camilo@gmail.com")
                .build();

        when(service.getAllStudents())
                .thenReturn(List.of(student));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name")
                        .value("Camilo"));
    }

    @Test
    void shouldCreateStudent() throws Exception {

        Student student = Student.builder()
                .id(1L)
                .name("Camilo")
                .email("camilo@gmail.com")
                .courseId(1L)
                .active(true)
                .build();

        when(service.createStudent(any()))
                .thenReturn(student);

        mockMvc.perform(post("/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name":"Camilo",
                                    "email":"camilo@gmail.com",
                                    "courseId":1,
                                    "active":true
                                }
                                """))
                .andExpect(status().isOk());
    }

    @Test
    void shouldGetStudentById() throws Exception {

        CourseDTO course = CourseDTO.builder()
                .id(1L)
                .name("Microservices")
                .teacher("Carlos")
                .build();

        StudentResponseDTO response =
                StudentResponseDTO.builder()
                        .id(1L)
                        .name("Camilo")
                        .email("camilo@gmail.com")
                        .course(course)
                        .build();

        when(service.getStudentById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name")
                        .value("Camilo"));
    }

    @Test
    void shouldUpdateStudent() throws Exception {

        Student student = Student.builder()
                .id(1L)
                .name("Camilo Updated")
                .email("camilo@gmail.com")
                .courseId(1L)
                .active(true)
                .build();

        when(service.updateStudent(
                eq(1L),
                any(Student.class)
        )).thenReturn(student);

        mockMvc.perform(
                        put("/students/1")
                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )
                                .content("""
                                {
                                    "name":"Camilo Updated",
                                    "email":"camilo@gmail.com",
                                    "courseId":1,
                                    "active":true
                                }
                                """)
                )
                .andExpect(status().isOk());
    }

    @Test
    void shouldDeleteStudent() throws Exception {

        doNothing().when(service)
                .deleteStudent(1L);

        mockMvc.perform(delete("/students/1"))
                .andExpect(status().isOk());
    }
}