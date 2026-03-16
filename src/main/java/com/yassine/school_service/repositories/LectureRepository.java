package com.yassine.school_service.repositories;

import com.yassine.school_service.entities.Lecture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LectureRepository extends JpaRepository<Lecture, Long> {

    @Query(value = "SELECT * from lecture WHERE section_id = id", nativeQuery = true)
    List<Lecture> findLecturesBySectionId(Long id);
}
