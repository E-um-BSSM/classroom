package eum.classroom.global.exception;

import eum.classroom.global.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ScheduleException.class)
    public ResponseEntity<ApiResponse<String>> handleScheduleUserNotFoundException(ScheduleException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.fail("[ERROR: Classroom/Schedule]  " + e.getMessage()));
    }

    @ExceptionHandler(ClassroomException.class)
    public ResponseEntity<ApiResponse<String>> handleScheduleUserNotFoundException(ClassroomException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.fail("[ERROR: Classroom/?]  " + e.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> handleException(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.fail("[ERROR: ?/?]  " + e.getMessage()));
    }
}
