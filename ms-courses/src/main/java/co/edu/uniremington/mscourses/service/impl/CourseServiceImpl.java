package co.edu.uniremington.mscourses.service.impl;

import co.edu.uniremington.mscourses.entity.Course;
import co.edu.uniremington.mscourses.exception.NoSlotsAvailableException;
import co.edu.uniremington.mscourses.repository.CourseRepository;
import co.edu.uniremington.mscourses.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repository;

    @Override
    public Course createCourse(Course course) {
        return repository.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    @Override
    public Course getCourseById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found")
                );
    }

    @Override
    public Course updateCourse(Long id, Course course) {

        Course existingCourse = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found")
                );

        existingCourse.setName(course.getName());
        existingCourse.setTeacher(course.getTeacher());
        existingCourse.setSlotsAvailable(
                course.getSlotsAvailable()
        );

        return repository.save(existingCourse);
    }

    @Override
    public void deleteCourse(Long id) {

        Course course = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found")
                );

        repository.delete(course);
    }

    @Override
    public void reserveSlot(Long courseId) {

        Course course = repository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException("Course not found")
                );

        if (course.getSlotsAvailable() <= 0) {

            throw new NoSlotsAvailableException(
                    "No slots available for this course"
            );
        }

        course.setSlotsAvailable(
                course.getSlotsAvailable() - 1
        );

        repository.save(course);
    }

    @Override
    public void releaseSlot(Long courseId) {

        Course course = repository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException("Course not found")
                );

        course.setSlotsAvailable(
                course.getSlotsAvailable() + 1
        );

        repository.save(course);
    }
}