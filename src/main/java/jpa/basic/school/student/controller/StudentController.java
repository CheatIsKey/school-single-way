package jpa.basic.school.student.controller;

import jpa.basic.school.student.dto.CreateStudentRequest;
import jpa.basic.school.student.dto.CreateStudentResponse;
import jpa.basic.school.student.dto.SearchStudentsResponse;
import jpa.basic.school.student.entity.Student;
import jpa.basic.school.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/students")
    public ResponseEntity<CreateStudentResponse> addStudent(@RequestBody CreateStudentRequest request) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.save(request));
    }

    @GetMapping("/students")
    public ResponseEntity<List<SearchStudentsResponse>> searchStudents(@RequestParam(required = false) String schoolClassName) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.search(schoolClassName));
    }
}
