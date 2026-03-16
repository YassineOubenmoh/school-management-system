package com.yassine.school_service.services;

import com.yassine.school_service.dtos.LectureRequest;
import com.yassine.school_service.dtos.LectureResponse;
import com.yassine.school_service.dtos.LecturesSameSection;
import com.yassine.school_service.entities.Lecture;
import com.yassine.school_service.exceptions.LectureNotFoundException;
import com.yassine.school_service.mappers.LectureMapper;
import com.yassine.school_service.repositories.LectureRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LectureService {

    private final LectureRepository lectureRepository;
    private final LectureMapper lectureMapper;

    public LectureService(LectureRepository lectureRepository, LectureMapper lectureMapper) {
        this.lectureRepository = lectureRepository;
        this.lectureMapper = lectureMapper;
    }

    public LectureResponse getLectureById(Long id){
        Optional<Lecture> lecture = lectureRepository.findById(id);
        return lectureMapper.mapEntityToLectureResponse(lecture
                .orElseThrow(() -> new LectureNotFoundException("The lecture wasn't found !")));
    }

    public List<LectureResponse> getAllLectures(){
        List<Lecture> lectures = lectureRepository.findAll();
        List<LectureResponse> lectureResponses = new ArrayList<>();
        for (Lecture lecture : lectures){
            lectureResponses.add(
                    lectureMapper.mapEntityToLectureResponse(lecture)
            );
        }
        return lectureResponses;
    }

    public LectureResponse addLecture(LectureRequest lectureRequest){
        Lecture lecture = lectureRepository.save(lectureMapper.mapLectureRequestToEntity(lectureRequest));
        return lectureMapper.mapEntityToLectureResponse(lecture);
    }

    public LectureResponse updateLecture(Long id, LectureRequest updatedLecture){
        Lecture existingLecture = lectureRepository.findById(id)
                .orElseThrow(() -> new LectureNotFoundException("Lecture not found !"));
        existingLecture.setName(updatedLecture.getName());
        return lectureMapper.mapEntityToLectureResponse(existingLecture);
    }

    public void deleteLecture(Long id){
        Optional<Lecture> lecture = lectureRepository.findById(id);
        lectureRepository.delete(lecture
                .orElseThrow(() -> new LectureNotFoundException("Lecture not found !")));
    }

    /*
    public LecturesSameSection getLectureBySectionId(Long id){
        List<Lecture> lectures = lectureRepository.findLecturesBySectionId(id);
    }

     */
}
