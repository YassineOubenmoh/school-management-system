package com.yassine.school_service.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class LectureRequest {
    private Long id;
    private String name;
    private Long sectionId;
}
