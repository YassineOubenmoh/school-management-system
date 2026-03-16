package com.yassine.school_service.mappers;

import com.yassine.school_service.dtos.SectionRequest;
import com.yassine.school_service.dtos.SectionResponse;
import com.yassine.school_service.entities.Section;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class SectionMapper {

    public Section mapSectionRequestToEntity(SectionRequest sectionRequest){
        return Section.builder()
                .name(sectionRequest.getName())
                .orderName(sectionRequest.getOrderName())
                .build();
    }

    public SectionResponse mapEntityToSectionResponse(Section section){
        return SectionResponse.builder()
                .name(section.getName())
                .orderName(section.getOrderName())
                .courses(section.getCourses())
                .lectures(section.getLectures())
                .build();
    }


}
