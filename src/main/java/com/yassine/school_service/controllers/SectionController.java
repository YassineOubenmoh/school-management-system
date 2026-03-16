package com.yassine.school_service.controllers;

import com.yassine.school_service.dtos.SectionRequest;
import com.yassine.school_service.dtos.SectionResponse;
import com.yassine.school_service.entities.Section;
import com.yassine.school_service.mappers.SectionMapper;
import com.yassine.school_service.services.SectionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/section")
public class SectionController {

    private final SectionService sectionService;
    private final SectionMapper sectionMapper;

    public SectionController(SectionService sectionService, SectionMapper sectionMapper) {
        this.sectionService = sectionService;
        this.sectionMapper = sectionMapper;
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<SectionResponse> getSectionById(@PathVariable("id") Long id){
        SectionResponse sectionResponse = sectionService.getSectionById(id);
        return new ResponseEntity<>(sectionResponse, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<SectionResponse>> getAllSections(){
        List<SectionResponse> sectionResponses = sectionService.getAllSections();
        return new ResponseEntity<>(sectionResponses, HttpStatus.CREATED);
    }

    @PostMapping("/add")
    public ResponseEntity<SectionResponse> addNewSection(@RequestBody SectionRequest sectionRequest){
        Section section = sectionService.addRequest(sectionRequest);
        return new ResponseEntity<>(sectionMapper.mapEntityToSectionResponse(section), HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<SectionResponse> updateSection(@PathVariable("id") Long id, @RequestBody SectionRequest sectionUpdated){
        Section section = sectionService.updateSection(id, sectionUpdated);
        return new ResponseEntity<>(sectionMapper.mapEntityToSectionResponse(section), HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSection(@PathVariable("id") Long id){
        sectionService.deleteSection(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
