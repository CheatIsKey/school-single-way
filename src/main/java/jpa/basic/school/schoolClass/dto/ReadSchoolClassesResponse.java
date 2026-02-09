package jpa.basic.school.schoolClass.dto;

import jpa.basic.school.schoolClass.entity.SchoolClass;

public record ReadSchoolClassesResponse(
        Long id,
        String name
) {
    public ReadSchoolClassesResponse(SchoolClass schoolClass) {
        this(schoolClass.getId(), schoolClass.getName());
    }
}
