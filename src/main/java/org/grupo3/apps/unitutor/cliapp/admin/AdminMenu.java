package org.grupo3.apps.unitutor.cliapp.admin;

import org.grupo3.contexts.unitutor.course.application.CourseCreator;
import org.grupo3.contexts.unitutor.course.infrastructure.MySQLCourseRepository;
import org.grupo3.contexts.unitutor.mentor.application.MentorCreator;
import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentor.infrastructure.MySQLMentorRepository;
import org.grupo3.contexts.unitutor.student.application.StudentCreator;
import org.grupo3.contexts.unitutor.student.infrastructure.MySQLStudentRepository;

import java.util.Scanner;

public class AdminMenu {
    private final Scanner scanner;
    private final MentorCreator mentorCreator;
    private final CourseCreator courseCreator;
    private final StudentCreator studentCreator;

    public AdminMenu(Scanner scanner) {
        this.scanner = scanner;
        this.mentorCreator = new MentorCreator(new MySQLMentorRepository());
        this.courseCreator = new CourseCreator(new MySQLCourseRepository());
        this.studentCreator = new StudentCreator(new MySQLStudentRepository());
    }

    public void createMentor() {
    }

    public void createCourse() {
    }

    public void createStudent() {
    }
}
