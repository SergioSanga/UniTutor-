package org.grupo3.contexts.unitutor.course.application;
import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.course.domain.CourseRepository;

import java.util.regex.Pattern;

public class CourseCreator {
    public final CourseRepository repository;

    public CourseCreator(CourseRepository repository) {
        this.repository = repository;
    }

    public Course create(String name, String code, Integer year, Integer module, Integer semester, Integer credits) {
        validateName(name);
        validateCode(code);
        validateYear(year);
        validateModule(module);
        validateSemester(semester);
        validateCredits(credits);

        Course courseWithoutId = Course.createWithoutId(name, code, year, module, semester, credits);

        System.out.println(courseWithoutId);

        return repository.save(courseWithoutId);
    }

    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("The name is invalid.");
        }
    }

    private void validateCode(String code) {
        Pattern pattern = Pattern.compile("^[A-Z]{3}[1-9]{3}$");
        if (code == null || !pattern.matcher(code).matches()) {
            throw new IllegalArgumentException("The code is invalid.");
        }
    }

    private void validateYear(Integer year) {
        if (year == null || year < 2025) {
            throw new IllegalArgumentException("The year is invalid.");
        }
    }

    private void validateModule(Integer module) {
        if (module == null || module < 1) {
            throw new IllegalArgumentException("The module is invalid.");
        }
    }

    private void validateSemester(Integer semester) {
        if (semester == null || semester != 1 && semester != 2) {
            throw new IllegalArgumentException("The semester is invalid.");
        }
    }

    private void validateCredits(Integer credits) {
        if (credits == null || credits < 1) {
            throw new IllegalArgumentException("The credits are invalid.");
        }
    }
}
