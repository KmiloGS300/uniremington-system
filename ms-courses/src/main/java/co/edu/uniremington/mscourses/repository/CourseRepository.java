package co.edu.uniremington.mscourses.repository;

import co.edu.uniremington.mscourses.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}