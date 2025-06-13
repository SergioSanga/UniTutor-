package org.grupo3.contexts.unitutor.course.application;

import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.course.domain.CourseDoesNotExist;
import org.grupo3.contexts.unitutor.course.domain.CourseRepository;

public class ByCodeCourseFinder {
    private final CourseRepository courseRepository;

    public ByCodeCourseFinder(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course findCourseByCode(String code) {
        return courseRepository.searchByCode(code)
                .orElseThrow(() -> new CourseDoesNotExist());
    }
}
