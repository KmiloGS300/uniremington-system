package co.edu.uniremington.mscourses.service.impl;

import co.edu.uniremington.mscourses.entity.Course;
import co.edu.uniremington.mscourses.exception.NoSlotsAvailableException;
import co.edu.uniremington.mscourses.repository.CourseRepository;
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
class CourseServiceImplTest {

    @Mock
    private CourseRepository repository;

    @InjectMocks
    private CourseServiceImpl service;

    @Test
    void shouldCreateCourse() {

        Course course = Course.builder()
                .id(1L)
                .name("Microservices")
                .teacher("Carlos")
                .slotsAvailable(10)
                .build();

        when(repository.save(course))
                .thenReturn(course);

        Course result = service.createCourse(course);

        assertNotNull(result);
        assertEquals("Microservices", result.getName());
    }

    @Test
    void shouldGetAllCourses() {

        Course course = Course.builder()
                .id(1L)
                .name("Microservices")
                .build();

        when(repository.findAll())
                .thenReturn(List.of(course));

        List<Course> result = service.getAllCourses();

        assertEquals(1, result.size());
    }

    @Test
    void shouldGetCourseById() {

        Course course = Course.builder()
                .id(1L)
                .name("Microservices")
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(course));

        Course result = service.getCourseById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void shouldUpdateCourse() {

        Course existing = Course.builder()
                .id(1L)
                .name("Old")
                .teacher("Teacher")
                .slotsAvailable(5)
                .build();

        Course updated = Course.builder()
                .name("New")
                .teacher("Carlos")
                .slotsAvailable(10)
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(repository.save(any(Course.class)))
                .thenReturn(existing);

        Course result = service.updateCourse(1L, updated);

        assertEquals("New", result.getName());
        assertEquals("Carlos", result.getTeacher());
    }

    @Test
    void shouldDeleteCourse() {

        Course course = Course.builder()
                .id(1L)
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(course));

        service.deleteCourse(1L);

        verify(repository).delete(course);
    }

    @Test
    void shouldReserveSlot() {

        Course course = Course.builder()
                .id(1L)
                .slotsAvailable(2)
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(course));

        service.reserveSlot(1L);

        assertEquals(1, course.getSlotsAvailable());

        verify(repository).save(course);
    }

    @Test
    void shouldThrowExceptionWhenNoSlotsAvailable() {

        Course course = Course.builder()
                .id(1L)
                .slotsAvailable(0)
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(course));

        assertThrows(
                NoSlotsAvailableException.class,
                () -> service.reserveSlot(1L)
        );
    }

    @Test
    void shouldReleaseSlot() {

        Course course = Course.builder()
                .id(1L)
                .slotsAvailable(5)
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(course));

        service.releaseSlot(1L);

        assertEquals(6, course.getSlotsAvailable());

        verify(repository).save(course);
    }
}