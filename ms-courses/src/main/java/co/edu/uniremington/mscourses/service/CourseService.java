package co.edu.uniremington.mscourses.service;

import co.edu.uniremington.mscourses.entity.Course;

import java.util.List;

public interface CourseService {

    Course createCourse(Course course);

    List<Course> getAllCourses();

    Course getCourseById(Long id);

    Course updateCourse(Long id, Course course);

    void deleteCourse(Long id);

    void reserveSlot(Long courseId);

    void releaseSlot(Long courseId);
}