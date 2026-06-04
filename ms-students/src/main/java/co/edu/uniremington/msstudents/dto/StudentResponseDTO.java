package co.edu.uniremington.msstudents.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponseDTO {

    private Long id;

    private String name;

    private String email;

    private CourseDTO course;
}