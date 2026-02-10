package eum.classroom.domain.member.application.exception;

public class WaitingListNotFoundException extends RuntimeException {
    public WaitingListNotFoundException() { super ("해당 WaitingList는 존재하지 않습니다."); }
}
