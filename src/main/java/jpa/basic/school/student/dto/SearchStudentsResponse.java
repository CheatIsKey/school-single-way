package jpa.basic.school.student.dto;

public record SearchStudentsResponse(
        Long studentId,
        String studentName,
        String schoolClassName
) {
}
