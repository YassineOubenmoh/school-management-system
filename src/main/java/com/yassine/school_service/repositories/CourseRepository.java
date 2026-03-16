package com.yassine.school_service.repositories;

import com.yassine.school_service.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
