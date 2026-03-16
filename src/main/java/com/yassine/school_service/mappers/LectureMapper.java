package com.yassine.school_service.mappers;

import com.yassine.school_service.dtos.LectureRequest;
import com.yassine.school_service.dtos.LectureResponse;
import com.yassine.school_service.dtos.LecturesSameSection;
import com.yassine.school_service.entities.Lecture;
import com.yassine.school_service.entities.ResourceEntity;
import com.yassine.school_service.entities.Section;
import com.yassine.school_service.exceptions.LectureNotFoundException;
import com.yassine.school_service.exceptions.SectionNotFoundException;
import com.yassine.school_service.repositories.SectionRepository;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
@Data
@AllArgsConstructor
public class LectureMapper {

    private final SectionRepository sectionRepository;

    public Lecture mapLectureRequestToEntity(LectureRequest lectureRequest){

        Section section = sectionRepository.findById(lectureRequest.getSectionId())
                .orElseThrow(() -> new SectionNotFoundException("Section not found !"));

        return Lecture.builder()
                .id(lectureRequest.getId())
                .name(lectureRequest.getName())
                .section(section)
                .resource(new ResourceEntity())
                .build();
    }

    public LectureResponse mapEntityToLectureResponse(Lecture lectureEntity){
        return LectureResponse.builder()
                .name(lectureEntity.getName())
                .resource(lectureEntity.getResource())
                .build();
    }


}
