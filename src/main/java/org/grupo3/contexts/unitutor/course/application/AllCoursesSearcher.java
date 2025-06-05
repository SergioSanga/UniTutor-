package org.grupo3.contexts.unitutor.course.application;

import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.course.domain.CourseRepository;

import java.util.List;

public class AllCoursesSearcher {
    private final CourseRepository repository;

    public AllCoursesSearcher(CourseRepository repository) {
        this.repository = repository;
    }

    public List<Course> searchAll() {
        return repository.serchAllCourse();
    }
}
