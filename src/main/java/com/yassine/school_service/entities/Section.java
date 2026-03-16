package com.yassine.school_service.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Section {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String orderName;

    @OneToMany(mappedBy = "section", cascade = CascadeType.ALL)
    @JsonManagedReference("section_lecture")
    private List<Lecture> lectures;

    @OneToMany(mappedBy = "section", cascade = CascadeType.ALL)
    @JsonManagedReference("section_course")
    private List<Course> courses;
}
