package org.grupo3.apps.unitutor.cliapp.mentor;

import org.grupo3.contexts.unitutor.course.application.AllCoursesSearcher;
import org.grupo3.contexts.unitutor.course.domain.CourseRepository;
import org.grupo3.contexts.unitutor.course.infrastructure.MySQLCourseRepository;
import org.grupo3.contexts.unitutor.mentor.infrastructure.MySQLMentorRepository;
import org.grupo3.contexts.unitutor.mentoring.application.MentoringCreator;
import org.grupo3.contexts.unitutor.mentoring.infrastructure.MySQLMentoringRepository;

import java.util.Scanner;

public class MentorMenu {
    private final Scanner scanner;
    private final AllCoursesSearcher allCoursesSearcher;
    private final MentoringCreator mentoringCreator;

    public MentorMenu(Scanner scanner) {
        this.scanner = scanner;

        CourseRepository courseRepository = new MySQLCourseRepository();

        this.allCoursesSearcher = new AllCoursesSearcher(courseRepository);
        this.mentoringCreator = new MentoringCreator(new MySQLMentoringRepository(), new MySQLMentorRepository(), courseRepository);
    }

    public void createMentoring() {
    }
}
