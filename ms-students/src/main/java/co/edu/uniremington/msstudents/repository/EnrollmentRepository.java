package co.edu.uniremington.msstudents.repository;

import co.edu.uniremington.msstudents.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository
        extends JpaRepository<Enrollment, Long> {
}