package co.edu.uniremington.mscourses.controller;

import co.edu.uniremington.mscourses.entity.Course;
import co.edu.uniremington.mscourses.service.CourseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CourseController.class)
class CourseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CourseService service;

    @Test
    void shouldReturnCourses() throws Exception {

        Course course = Course.builder()
                .id(1L)
                .name("Microservices")
                .teacher("Carlos")
                .slotsAvailable(10)
                .build();

        when(service.getAllCourses())
                .thenReturn(List.of(course));

        mockMvc.perform(get("/courses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name")
                        .value("Microservices"));
    }

    @Test
    void shouldGetCourseById() throws Exception {

        Course course = Course.builder()
                .id(1L)
                .name("Microservices")
                .teacher("Carlos")
                .slotsAvailable(10)
                .build();

        when(service.getCourseById(1L))
                .thenReturn(course);

        mockMvc.perform(get("/courses/1"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldCreateCourse() throws Exception {

        Course course = Course.builder()
                .id(1L)
                .name("Microservices")
                .teacher("Carlos")
                .slotsAvailable(10)
                .build();

        when(service.createCourse(any()))
                .thenReturn(course);

        mockMvc.perform(post("/courses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name":"Microservices",
                                    "teacher":"Carlos",
                                    "slotsAvailable":10
                                }
                                """))
                .andExpect(status().isOk());
    }

    @Test
    void shouldDeleteCourse() throws Exception {

        doNothing().when(service)
                .deleteCourse(1L);

        mockMvc.perform(delete("/courses/1"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReserveSlot() throws Exception {

        doNothing().when(service)
                .reserveSlot(1L);

        mockMvc.perform(post("/courses/reserve/1"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReleaseSlot() throws Exception {

        doNothing().when(service)
                .releaseSlot(1L);

        mockMvc.perform(post("/courses/release/1"))
                .andExpect(status().isOk());
    }
}