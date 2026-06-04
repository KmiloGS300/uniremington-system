package co.edu.uniremington.msstudents.service;

import co.edu.uniremington.msstudents.entity.Enrollment;

import java.util.List;

public interface EnrollmentService {

    Enrollment enrollStudent(
            Long studentId,
            Long courseId
    );

    Enrollment cancelEnrollment(
            Long enrollmentId
    );

    List<Enrollment> getAllEnrollments();
}