package co.edu.uniremington.msstudents.controller;

import co.edu.uniremington.msstudents.entity.Enrollment;
import co.edu.uniremington.msstudents.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService service;

    @PostMapping("/student/{studentId}/course/{courseId}")
    public Enrollment enrollStudent(
            @PathVariable Long studentId,
            @PathVariable Long courseId
    ) {

        return service.enrollStudent(
                studentId,
                courseId
        );
    }

    @PutMapping("/cancel/{enrollmentId}")
    public Enrollment cancelEnrollment(
            @PathVariable Long enrollmentId
    ) {

        return service.cancelEnrollment(
                enrollmentId
        );
    }

    @GetMapping
    public List<Enrollment> getAllEnrollments() {

        return service.getAllEnrollments();
    }
}