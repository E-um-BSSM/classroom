package eum.classroom.global.exception;

import eum.classroom.domain.announcement.application.exception.AnnouncementNotFoundException;
import eum.classroom.domain.assignment.application.exception.SubmissionNotFoundException;
import eum.classroom.global.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ScheduleException.class)
    public ResponseEntity<ApiResponse<String>> scheduleHandleException(ScheduleException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.fail("[ERROR: Classroom/Schedule]  " + e.getMessage()));
    }

    @ExceptionHandler(MemberException.class)
    public ResponseEntity<ApiResponse<String>> memberHandleException(MemberException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.fail("[ERROR: Classroom/Member]  " + e.getMessage()));
    }

    @ExceptionHandler(SubmissionException.class)
    public ResponseEntity<ApiResponse<String>> submissionHandleException(SubmissionException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.fail("[ERROR: Classroom/submission]  " + e.getMessage()));
    }

    @ExceptionHandler(AssignmentException.class)
    public ResponseEntity<ApiResponse<String>> assignmentHandleException(AssignmentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.fail("[ERROR: Classroom/Assignment]  " + e.getMessage()));
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<String>> unauthorizedHandleException(UnauthorizedException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ApiResponse.fail(e.getMessage()));
    }

    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<ApiResponse<String>> securityHandleException(SecurityException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(ApiResponse.fail(e.getMessage()));
    }

    @ExceptionHandler(AnnouncementNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> announcementNotFoundHandleException(AnnouncementNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.fail(e.getMessage()));
    }

    @ExceptionHandler(SubmissionNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> submissionNotFoundHandleException(SubmissionNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.fail(e.getMessage()));
    }

    @ExceptionHandler(ClassroomException.class)
    public ResponseEntity<ApiResponse<String>> classroomHandleException(ClassroomException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.fail("[ERROR: Classroom/?]  " + e.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> globalHandleException(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.fail("[ERROR: ?/?]  " + e.getMessage()));
    }
}
