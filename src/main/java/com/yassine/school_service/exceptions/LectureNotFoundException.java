package com.yassine.school_service.exceptions;

public class LectureNotFoundException extends RuntimeException {
  public LectureNotFoundException(String message) {
    super(message);
  }
}
