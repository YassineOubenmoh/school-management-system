package com.yassine.school_service.dtos;

import com.yassine.school_service.entities.Lecture;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@Builder
@NoArgsConstructor
@Data
public class LecturesSameSection {

    private Long sectionId;
    private List<LectureResponse> lectureResponses;
}
