package jpa.basic.school.student.entity;

import jakarta.persistence.*;
import jpa.basic.school.schoolClass.entity.SchoolClass;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "students")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "school_class_id", nullable = false)
    private SchoolClass schoolClass;

    public Student(String name, SchoolClass schoolClass) {
        this.name = name;
        this.schoolClass = schoolClass;
    }
}
