package eum.classroom.global.authorization;

import eum.classroom.global.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class ClassroomAuthorizationAspect {

    private final ClassAuthorizationService classAuthorizationService;
    private final JwtUtil jwtUtil;

    @Before("@annotation(requireRole)")
    public void checkClassroomRole(
            JoinPoint joinPoint,
            RequireClassroomRole requireRole
    ) {
        Long classroomId = extractClassroomId(joinPoint.getArgs());
        String userId = jwtUtil.getCurrentUserId(); // SecurityContext 기준

        ClassroomRole requiredRole = requireRole.value();

        authorizationService.requireRole(
                classroomId,
                userId,
                requiredRole
        );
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
