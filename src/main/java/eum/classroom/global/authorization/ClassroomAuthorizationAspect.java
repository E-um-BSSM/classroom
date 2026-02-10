package eum.classroom.global.authorization;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class ClassroomAuthorizationAspect {

    private final ClassAuthorizationService classAuthorizationService;

    @Before("@annotation(requireRole)")
    public void checkClassroomRole(
            JoinPoint joinPoint,
            RequireClassroomRole requireRole
    ) {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long classroomId = extractClassroomId(joinPoint.getArgs());
        // Use userId and classroomId for authorization checks
    }

    private Long extractClassroomId(Object[] args) {
        for (Object arg : args) {
            if (arg instanceof Long) {
                return (Long) arg;
            }
        }
        throw new IllegalArgumentException("classroomId not found");
    }
}
