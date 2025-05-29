package org.grupo3.contexts.unitutor.course.domain;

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
