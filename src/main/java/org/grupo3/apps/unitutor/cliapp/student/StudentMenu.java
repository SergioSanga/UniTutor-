package org.grupo3.apps.unitutor.cliapp.student;

import org.grupo3.contexts.unitutor.course.application.AllCoursesSearcher;
import org.grupo3.contexts.unitutor.course.infrastructure.MySQLCourseRepository;
import org.grupo3.contexts.unitutor.mentoring.application.AllMentoringSearcher;
import org.grupo3.contexts.unitutor.mentoring.infrastructure.MySQLMentoringRepository;
import org.grupo3.contexts.unitutor.student.domain.StudentRepository;
import org.grupo3.contexts.unitutor.student.infrastructure.MySQLStudentRepository;
import org.grupo3.contexts.unitutor.studentMentoring.application.StudentMentoringCreator;
import org.grupo3.contexts.unitutor.studentMentoring.infrastructure.MySQLStudentMentoringRepository;
import org.grupo3.contexts.unitutor.studentcourse.application.StudentCourseCreator;
import org.grupo3.contexts.unitutor.studentcourse.infrastructure.MySQLStudentCourseRepository;

import java.util.Scanner;

public class StudentMenu {
    private final Scanner scanner;
    private final AllCoursesSearcher allCoursesSearcher;
    private final StudentCourseCreator studentCourseCreator;
    private final AllMentoringSearcher allMentoringSearcher;
    private final StudentMentoringCreator studentMentoringCreator;

    public StudentMenu(Scanner scanner) {
        this.scanner = scanner;

        StudentRepository studentRepository = new MySQLStudentRepository();

        this.allCoursesSearcher = new AllCoursesSearcher(new MySQLCourseRepository());
        this.studentCourseCreator = new StudentCourseCreator(new MySQLStudentCourseRepository(), studentRepository);
        this.allMentoringSearcher = new AllMentoringSearcher(new MySQLMentoringRepository());
        this.studentMentoringCreator = new StudentMentoringCreator(new MySQLStudentMentoringRepository(), studentRepository);
    }

    public void createStudentCourse() {
    }

    public void createStudentMentoring() {
    }
}
