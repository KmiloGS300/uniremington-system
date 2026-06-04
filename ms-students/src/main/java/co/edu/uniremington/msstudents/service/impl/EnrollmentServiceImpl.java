package co.edu.uniremington.msstudents.service.impl;

import co.edu.uniremington.msstudents.client.CourseClient;
import co.edu.uniremington.msstudents.entity.Enrollment;
import co.edu.uniremington.msstudents.entity.Student;
import co.edu.uniremington.msstudents.repository.EnrollmentRepository;
import co.edu.uniremington.msstudents.repository.StudentRepository;
import co.edu.uniremington.msstudents.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    private final StudentRepository studentRepository;

    private final CourseClient courseClient;

    @Override
    public Enrollment enrollStudent(
            Long studentId,
            Long courseId
    ) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new RuntimeException("Student not found")
                );

        if (!student.isActive()) {

            throw new RuntimeException(
                    "Student is inactive"
            );
        }

        courseClient.reserveSlot(courseId);

        Enrollment enrollment = Enrollment.builder()
                .studentId(studentId)
                .courseId(courseId)
                .status("ACTIVE")
                .build();

        return enrollmentRepository.save(enrollment);
    }

    @Override
    public Enrollment cancelEnrollment(
            Long enrollmentId
    ) {

        Enrollment enrollment =
                enrollmentRepository.findById(enrollmentId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Enrollment not found"
                                )
                        );

        enrollment.setStatus("CANCELLED");

        courseClient.releaseSlot(
                enrollment.getCourseId()
        );

        return enrollmentRepository.save(enrollment);
    }

    @Override
    public List<Enrollment> getAllEnrollments() {

        return enrollmentRepository.findAll();
    }
}