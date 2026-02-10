package eum.classroom.global.authorization;

import eum.classroom.global.constclass.ClassroomRole;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequireClassroomRole {
    ClassroomRole value();
}
