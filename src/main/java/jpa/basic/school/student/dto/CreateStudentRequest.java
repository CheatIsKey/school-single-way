package jpa.basic.school.student.dto;

public record CreateStudentRequest(
        String studentName,
        String className
) {
}
