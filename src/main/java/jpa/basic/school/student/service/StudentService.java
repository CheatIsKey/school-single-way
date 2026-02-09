package jpa.basic.school.student.service;

import jpa.basic.school.schoolClass.entity.SchoolClass;
import jpa.basic.school.schoolClass.repository.SchoolClassRepository;
import jpa.basic.school.student.dto.CreateStudentRequest;
import jpa.basic.school.student.dto.CreateStudentResponse;
import jpa.basic.school.student.dto.SearchStudentsResponse;
import jpa.basic.school.student.entity.Student;
import jpa.basic.school.student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StudentService {

    private final StudentRepository studentRepository;
    private final SchoolClassRepository schoolClassRepository;

    @Transactional
    public CreateStudentResponse save(CreateStudentRequest request) {
        SchoolClass schoolClass = schoolClassRepository.findByName(request.className())
                .orElseThrow(() -> new NoSuchElementException("클래스가 없습니다."));

        Student student = new Student(request.studentName(), schoolClass);

        Student savedStudent = studentRepository.save(student);

        return new CreateStudentResponse(savedStudent.getId(), savedStudent.getName());
    }

    public List<SearchStudentsResponse> search(String schoolClassName) {
        List<Student> students = studentRepository.findBySchoolClass(schoolClassName);

        return students.stream()
                .map(student -> new SearchStudentsResponse(student.getId(), student.getName(), schoolClassName))
                .toList();
    }
}
