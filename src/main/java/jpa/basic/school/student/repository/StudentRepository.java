package jpa.basic.school.student.repository;

import jpa.basic.school.student.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    @Query("SELECT s FROM Student s WHERE s.schoolClass.name IS NULL OR s.schoolClass.name = :schoolClassName")
    List<Student> findBySchoolClass(@Param("schoolClassName") String schoolClassName);
}
