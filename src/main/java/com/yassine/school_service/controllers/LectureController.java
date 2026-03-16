package com.yassine.school_service.controllers;

import com.yassine.school_service.dtos.LectureRequest;
import com.yassine.school_service.dtos.LectureResponse;
import com.yassine.school_service.mappers.LectureMapper;
import com.yassine.school_service.services.LectureService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lecture")
@RequiredArgsConstructor
public class LectureController {

    private final LectureService lectureService;

    @GetMapping("/find/{id}")
    public ResponseEntity<LectureResponse> getLectureById(@PathVariable("id") Long id){
        LectureResponse lectureResponse = lectureService.getLectureById(id);
        return new ResponseEntity<>(lectureResponse, HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<LectureResponse>> getAllLectures(){
        List<LectureResponse> lectureResponses = lectureService.getAllLectures();
        return new ResponseEntity<>(lectureResponses, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<LectureResponse> addNewLecture(@RequestBody LectureRequest lectureRequest){
        LectureResponse lectureResponse = lectureService.addLecture(lectureRequest);
        return new ResponseEntity<>(lectureResponse, HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<LectureResponse> updateLecture(@PathVariable("id") Long id, @RequestBody LectureRequest lectureUpdated){
        LectureResponse lectureResponse = lectureService.updateLecture(id, lectureUpdated);
        return new ResponseEntity<>(lectureResponse, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteLecture(@PathVariable("id") Long id){
        lectureService.deleteLecture(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
