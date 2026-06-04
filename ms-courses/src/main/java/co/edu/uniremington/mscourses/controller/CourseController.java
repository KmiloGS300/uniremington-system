package co.edu.uniremington.mscourses.controller;

import co.edu.uniremington.mscourses.entity.Course;
import co.edu.uniremington.mscourses.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService service;

    @PostMapping
    public Course createCourse(
            @RequestBody Course course
    ) {

        return service.createCourse(course);
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return service.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getCourseById(
            @PathVariable Long id
    ) {

        return service.getCourseById(id);
    }

    @PutMapping("/{id}")
    public Course updateCourse(
            @PathVariable Long id,
            @RequestBody Course course
    ) {

        return service.updateCourse(id, course);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(
            @PathVariable Long id
    ) {

        service.deleteCourse(id);
    }

    @PostMapping("/reserve/{courseId}")
    public void reserveSlot(
            @PathVariable Long courseId
    ) {

        service.reserveSlot(courseId);
    }

    @PostMapping("/release/{courseId}")
    public void releaseSlot(
            @PathVariable Long courseId
    ) {

        service.releaseSlot(courseId);
    }
}