package com.yassine.school_service.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Lecture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @ManyToOne
    @JsonBackReference("section_lecture")
    @JoinColumn(name = "section_id")
    private Section section;

    @JsonManagedReference("lecture_resource")
    @OneToOne(mappedBy = "lecture", cascade = CascadeType.ALL)
    private ResourceEntity resource;
}
