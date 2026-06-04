package co.edu.uniremington.msstudents.client;

import co.edu.uniremington.msstudents.dto.CourseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "ms-courses")
public interface CourseClient {

    @GetMapping("/courses/{id}")
    CourseDTO getCourseById(
            @PathVariable Long id
    );

    @PostMapping("/courses/reserve/{courseId}")
    void reserveSlot(
            @PathVariable Long courseId
    );

    @PostMapping("/courses/release/{courseId}")
    void releaseSlot(
            @PathVariable Long courseId
    );
}