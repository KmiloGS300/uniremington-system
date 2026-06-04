package co.edu.uniremington.msstudents.service.impl;

import co.edu.uniremington.msstudents.client.CourseClient;
import co.edu.uniremington.msstudents.dto.CourseDTO;
import co.edu.uniremington.msstudents.dto.StudentResponseDTO;
import co.edu.uniremington.msstudents.entity.Student;
import co.edu.uniremington.msstudents.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest {

    @Mock
    private StudentRepository repository;

    @Mock
    private CourseClient courseClient;

    @InjectMocks
    private StudentServiceImpl service;

    @Test
    void shouldCreateStudent() {

        Student student = Student.builder()
                .id(1L)
                .name("Camilo")
                .email("camilo@gmail.com")
                .courseId(1L)
                .active(true)
                .build();

        when(repository.save(student))
                .thenReturn(student);

        Student result = service.createStudent(student);

        assertNotNull(result);
        assertEquals("Camilo", result.getName());
    }

    @Test
    void shouldGetAllStudents() {

        Student student = Student.builder()
                .id(1L)
                .name("Camilo")
                .build();

        when(repository.findAll())
                .thenReturn(List.of(student));

        List<Student> result = service.getAllStudents();

        assertEquals(1, result.size());
    }

    @Test
    void shouldGetStudentById() {

        Student student = Student.builder()
                .id(1L)
                .name("Camilo")
                .email("camilo@gmail.com")
                .courseId(1L)
                .build();

        CourseDTO course = CourseDTO.builder()
                .id(1L)
                .name("Microservices")
                .teacher("Carlos")
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(student));

        when(courseClient.getCourseById(1L))
                .thenReturn(course);

        StudentResponseDTO result =
                service.getStudentById(1L);

        assertNotNull(result);
        assertEquals("Camilo", result.getName());
    }

    @Test
    void shouldUpdateStudent() {

        Student existing = Student.builder()
                .id(1L)
                .name("Old")
                .email("old@gmail.com")
                .courseId(1L)
                .build();

        Student updated = Student.builder()
                .name("New")
                .email("new@gmail.com")
                .courseId(2L)
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(repository.save(any(Student.class)))
                .thenReturn(existing);

        Student result =
                service.updateStudent(1L, updated);

        assertEquals("New", result.getName());
    }

    @Test
    void shouldDeleteStudent() {

        Student student = Student.builder()
                .id(1L)
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(student));

        service.deleteStudent(1L);

        verify(repository).delete(student);
    }
}