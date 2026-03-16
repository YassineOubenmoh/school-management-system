package com.yassine.school_service.dtos;

import com.yassine.school_service.entities.ResourceEntity;
import com.yassine.school_service.entities.Section;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class LectureResponse {
    private String name;
    private ResourceEntity resource;
}
