package org.grupo3.contexts.unitutor.course.domain;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {
    Course save(Course course);
    Optional<Course> searchByCode(String code);
    List<Course> serchAllCourse();
}
