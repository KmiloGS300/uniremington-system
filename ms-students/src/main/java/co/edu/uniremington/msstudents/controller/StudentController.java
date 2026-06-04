package co.edu.uniremington.msstudents.controller;

import co.edu.uniremington.msstudents.dto.StudentRequestDTO;
import co.edu.uniremington.msstudents.dto.StudentResponseDTO;
import co.edu.uniremington.msstudents.entity.Student;
import co.edu.uniremington.msstudents.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @PostMapping
    public Student createStudent(
            @Valid @RequestBody StudentRequestDTO dto
    ) {

        Student student = Student.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .courseId(dto.getCourseId())
                .active(dto.isActive())
                .build();

        return service.createStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentResponseDTO getStudentById(
            @PathVariable Long id
    ) {

        return service.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDTO dto
    ) {

        Student student = Student.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .courseId(dto.getCourseId())
                .active(dto.isActive())
                .build();

        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(
            @PathVariable Long id
    ) {

        service.deleteStudent(id);
    }
}