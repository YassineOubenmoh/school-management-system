package com.yassine.school_service.services;

import com.yassine.school_service.dtos.SectionRequest;
import com.yassine.school_service.dtos.SectionResponse;
import com.yassine.school_service.entities.Section;
import com.yassine.school_service.exceptions.SectionNotFoundException;
import com.yassine.school_service.mappers.SectionMapper;
import com.yassine.school_service.repositories.SectionRepository;
import lombok.Builder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Builder
public class SectionService {

    private final SectionRepository sectionRepository;
    private final SectionMapper sectionMapper;

    public SectionService(SectionRepository sectionRepository, SectionMapper sectionMapper) {
        this.sectionRepository = sectionRepository;
        this.sectionMapper = sectionMapper;
    }

    public List<SectionResponse> getAllSections(){
        List<Section> sections = sectionRepository.findAll();
        List<SectionResponse> sectionResponses = new ArrayList<>();
        for(Section section : sections){
            sectionResponses.add(sectionMapper.mapEntityToSectionResponse(section));
        }
        return sectionResponses;
    }

    public SectionResponse getSectionById(Long id){
        Optional<Section> section = sectionRepository.findById(id);
        return sectionMapper.mapEntityToSectionResponse(section
                .orElseThrow(() -> new SectionNotFoundException("The section wasn't found !")));
    }

    public Section addRequest(SectionRequest sectionRequest){
        Section section = sectionMapper.mapSectionRequestToEntity(sectionRequest);
        return sectionRepository.save(section);
    }

    public void deleteSection(Long id){
        Optional<Section> section = sectionRepository.findById(id);
        sectionRepository.delete(section
                .orElseThrow(() -> new SectionNotFoundException("The section is not found !")));

    }

    public Section updateSection(Long id, SectionRequest sectionUpdated){
        Section existingSection = sectionRepository.findById(id)
                .orElseThrow(() -> new SectionNotFoundException("Section not found !"));

        Section updateSection = sectionMapper.mapSectionRequestToEntity(sectionUpdated);
        existingSection.setName(updateSection.getName());
        existingSection.setOrderName(updateSection.getOrderName());
        return sectionRepository.save(existingSection);
    }



}
