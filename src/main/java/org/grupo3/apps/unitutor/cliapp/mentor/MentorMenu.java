package org.grupo3.apps.unitutor.cliapp.mentor;

import org.grupo3.contexts.unitutor.course.application.AllCoursesSearcher;
import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.course.domain.CourseRepository;
import org.grupo3.contexts.unitutor.course.infrastructure.MySQLCourseRepository;
import org.grupo3.contexts.unitutor.mentor.infrastructure.MySQLMentorRepository;
import org.grupo3.contexts.unitutor.mentoring.application.MentoringCreator;
import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;
import org.grupo3.contexts.unitutor.mentoring.infrastructure.MySQLMentoringRepository;

import java.util.ArrayList;
import java.util.List;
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
        try {
            System.out.println("Ingrese la matricula del tutor: ");
            String mentorTution = this.scanner.next();

            System.out.println("***CREAR UNA TUTORIA***");

            System.out.println("Ingrese el nombte de la tutoria");
            String mentorigName = this.scanner.next();

            System.out.println("Ingrese la modalidad de la tutoria");
            String mentoringModality = this.scanner.next();

            System.out.println("Ingrese el numero de sala");
            Integer mentoringRoom = this.scanner.next();

            System.out.println("Ingrese el link de la reunion");
            String mentoringMeetingLink = this.scanner.next();

            List<Course> courses = this.allCoursesSearcher.searchAll();

            for (Course course : courses) {
                System.out.printf("Id: %d, Nombre: %S, Codigo: %s, Año: %d, Semestre: %d, Módulo: %d, Créditos: %d\\n\"," +
                        course.getId(), course.getName(), course.getCode(), course.getYear(), course.getSemester(), course.getModule(), course.getCredits());
            }

            System.out.println("Ingrese el codigo de la materia: ");
            String courseCode = this.scanner.next();

            Mentoring mentoring = this.mentoringCreator.create(mentorigName, mentoringModality, mentoringRoom, mentoringMeetingLink, mentorTution, courseCode);

            System.out.println("Tutoria registrada exitosamente");

            System.out.printf("Id: %d, Nombre: %s, Modalidad: %s, Sala: %d, Link de Reunión: %s\n", +
                    mentoring.getMentoringId(), mentoring.getName(), mentoring.getModality(), mentoring.getRoom(), mentoring.getMeetingLink());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
