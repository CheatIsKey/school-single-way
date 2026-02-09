package jpa.basic.school.schoolClass.controller;

import jpa.basic.school.schoolClass.dto.*;
import jpa.basic.school.schoolClass.service.SchoolClassService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class SchoolClassController {

    private final SchoolClassService schoolClassService;

    @PostMapping("/school-classes")
    public ResponseEntity<CreateSchoolClassResponse> createSchoolClass(@RequestBody CreateSchoolClassRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(schoolClassService.save(request));
    }

    @GetMapping("/school-classes")
    public ResponseEntity<List<ReadSchoolClassesResponse>> getSchoolClasses(){
        return ResponseEntity.status(HttpStatus.OK).body(schoolClassService.getAll());
    }

    @GetMapping("/school-classes/{schoolClassId}")
    public ResponseEntity<ReadSchoolClassResponse> getSchoolClass(@PathVariable Long schoolClassId){
        return ResponseEntity.status(HttpStatus.OK).body(schoolClassService.getOne(schoolClassId));
    }

    @PutMapping("/school-classes/{schoolClassId}")
    public ResponseEntity<UpdateSchoolClassResponse> updateSchoolClass(@PathVariable Long schoolClassId, @RequestBody UpdateSchoolClassRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(schoolClassService.update(schoolClassId, request));
    }

    @DeleteMapping("/school-classes/{schoolClassId}")
    public ResponseEntity<Void> deleteSchoolClass(@PathVariable Long schoolClassId){
        schoolClassService.delete(schoolClassId);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
