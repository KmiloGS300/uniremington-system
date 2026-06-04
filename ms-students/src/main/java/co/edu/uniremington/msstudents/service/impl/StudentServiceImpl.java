package co.edu.uniremington.msstudents.service.impl;

import co.edu.uniremington.msstudents.client.CourseClient;
import co.edu.uniremington.msstudents.dto.CourseDTO;
import co.edu.uniremington.msstudents.dto.StudentResponseDTO;
import co.edu.uniremington.msstudents.entity.Student;
import co.edu.uniremington.msstudents.repository.StudentRepository;
import co.edu.uniremington.msstudents.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    private final CourseClient courseClient;

    @Override
    public Student createStudent(Student student) {
        return repository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    @Override
    public StudentResponseDTO getStudentById(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        CourseDTO course = courseClient.getCourseById(student.getCourseId());

        return StudentResponseDTO.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .course(course)
                .build();
    }

    @Override
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setCourseId(student.getCourseId());

        return repository.save(existingStudent);
    }

    @Override
    public void deleteStudent(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        repository.delete(student);
    }
}