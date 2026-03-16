package com.yassine.school_service.dtos;

import com.yassine.school_service.entities.Course;
import com.yassine.school_service.entities.Lecture;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class SectionResponse {
    private String name;
    private String orderName;
    private List<Lecture> lectures;
    private List<Course> courses;
}
