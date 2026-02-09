package jpa.basic.school.schoolClass.service;

import jpa.basic.school.schoolClass.dto.*;
import jpa.basic.school.schoolClass.entity.SchoolClass;
import jpa.basic.school.schoolClass.repository.SchoolClassRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SchoolClassService {

    private final SchoolClassRepository schoolClassRepository;

    @Transactional
    public CreateSchoolClassResponse save(CreateSchoolClassRequest request) {
        SchoolClass schoolClass = new SchoolClass(request.name());

        SchoolClass savedSchoolClass = schoolClassRepository.save(schoolClass);

        return new CreateSchoolClassResponse(savedSchoolClass.getId(), savedSchoolClass.getName());
    }

    public List<ReadSchoolClassesResponse> getAll() {
        List<SchoolClass> schoolClasses = schoolClassRepository.findAll();

        return schoolClasses.stream()
                .map(ReadSchoolClassesResponse::new).toList();
    }

    public ReadSchoolClassResponse getOne(Long schoolClassId) {
        SchoolClass schoolClass = schoolClassRepository.findById(schoolClassId)
                .orElseThrow(() -> new NoSuchElementException("반이 없습니다."));

        return new ReadSchoolClassResponse(schoolClass.getId(), schoolClass.getName());
    }

    @Transactional
    public UpdateSchoolClassResponse update(Long schoolClassId, UpdateSchoolClassRequest request) {
        SchoolClass schoolClass = schoolClassRepository.findById(schoolClassId)
                .orElseThrow(() -> new NoSuchElementException("반이 없습니다."));

        schoolClass.update(request.name());
        return new UpdateSchoolClassResponse(schoolClass.getId(), schoolClass.getName());
    }

    public void delete(Long schoolClassId) {
        boolean exists = schoolClassRepository.existsById(schoolClassId);

        if (!exists) {
            throw new NoSuchElementException("반이 없습니다.");
        }

        schoolClassRepository.deleteById(schoolClassId);
    }
}
