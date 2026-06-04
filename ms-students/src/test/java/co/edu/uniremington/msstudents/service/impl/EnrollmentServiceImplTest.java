package co.edu.uniremington.msstudents.service.impl;

import co.edu.uniremington.msstudents.client.CourseClient;
import co.edu.uniremington.msstudents.entity.Enrollment;
import co.edu.uniremington.msstudents.entity.Student;
import co.edu.uniremington.msstudents.repository.EnrollmentRepository;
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
class EnrollmentServiceImplTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseClient courseClient;

    @InjectMocks
    private EnrollmentServiceImpl service;

    @Test
    void shouldEnrollStudent() {

        Student student = Student.builder()
                .id(1L)
                .active(true)
                .build();

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Enrollment enrollment = Enrollment.builder()
                .id(1L)
                .studentId(1L)
                .courseId(1L)
                .status("ACTIVE")
                .build();

        when(enrollmentRepository.save(any()))
                .thenReturn(enrollment);

        Enrollment result =
                service.enrollStudent(1L, 1L);

        assertEquals("ACTIVE", result.getStatus());
    }

    @Test
    void shouldThrowExceptionWhenStudentInactive() {

        Student student = Student.builder()
                .id(1L)
                .active(false)
                .build();

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        assertThrows(
                RuntimeException.class,
                () -> service.enrollStudent(1L, 1L)
        );
    }

    @Test
    void shouldCancelEnrollment() {

        Enrollment enrollment = Enrollment.builder()
                .id(1L)
                .courseId(1L)
                .status("ACTIVE")
                .build();

        when(enrollmentRepository.findById(1L))
                .thenReturn(Optional.of(enrollment));

        when(enrollmentRepository.save(any()))
                .thenReturn(enrollment);

        service.cancelEnrollment(1L);

        verify(courseClient).releaseSlot(1L);
    }

    @Test
    void shouldGetAllEnrollments() {

        Enrollment enrollment = Enrollment.builder()
                .id(1L)
                .build();

        when(enrollmentRepository.findAll())
                .thenReturn(List.of(enrollment));

        List<Enrollment> result =
                service.getAllEnrollments();

        assertEquals(1, result.size());
    }
}