package co.edu.uniremington.msstudents.service;

import co.edu.uniremington.msstudents.entity.Student;
import co.edu.uniremington.msstudents.dto.StudentResponseDTO;

import java.util.List;

public interface StudentService {

    Student createStudent(Student student);

    List<Student> getAllStudents();

    StudentResponseDTO getStudentById(Long id);

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);
}