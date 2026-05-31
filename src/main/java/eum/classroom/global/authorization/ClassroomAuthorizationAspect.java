package eum.classroom.global.authorization;

import eum.classroom.global.constclass.ClassroomRole;
import eum.classroom.global.exception.UnauthorizedException;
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

        ClassroomRole actualRole = classAuthorizationService.getRole(classroomId, userId);
        ClassroomRole requiredRole = requireRole.value();

        if (actualRole != requiredRole) {
            throw new UnauthorizedException(
                    "Required role: " + requiredRole + ", but user has: " + actualRole
            );
        }
    }

    private Long extractClassroomId(Object[] args) {
        for (Object arg : args) {
            if (arg instanceof Long) {
                return (Long) arg;
            }
        }
        throw new IllegalArgumentException("classroomId not found in method arguments");
    }
}
