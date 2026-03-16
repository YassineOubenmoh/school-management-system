package com.yassine.school_service.repositories;

import com.yassine.school_service.entities.Section;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;

public interface SectionRepository extends JpaRepository<Section, Long> {

}
