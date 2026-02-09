package jpa.basic.school.schoolClass.dto;

import jpa.basic.school.schoolClass.entity.SchoolClass;

public record CreateSchoolClassResponse(
        Long id,
        String name
) {
    public CreateSchoolClassResponse(SchoolClass schoolClass) {
        this(schoolClass.getId(), schoolClass.getName());
    }
}
