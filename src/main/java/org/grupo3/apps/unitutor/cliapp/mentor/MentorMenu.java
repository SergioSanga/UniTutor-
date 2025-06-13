package org.grupo3.apps.unitutor.cliapp.mentor;

import org.grupo3.contexts.unitutor.course.application.AllCoursesSearcher;
import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.course.domain.CourseRepository;
import org.grupo3.contexts.unitutor.course.infrastructure.MySQLCourseRepository;
import org.grupo3.contexts.unitutor.mentor.infrastructure.MySQLMentorRepository;
import org.grupo3.contexts.unitutor.mentoring.application.MentoringCreator;
import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;
import org.grupo3.contexts.unitutor.mentoring.infrastructure.MySQLMentoringRepository;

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
            System.out.println("***CREAR UNA TUTORIA***");

            System.out.print("Ingrese la matricula del tutor: ");
            String mentorTuition = this.scanner.next();

            System.out.print("Ingrese el nombre de la tutoria: ");
            String mentoringName = this.scanner.next();

            System.out.print("Ingrese la modalidad: ");
            String mentoringModality = this.scanner.next();

            System.out.print("Ingrese el numero de sala: ");
            Integer mentoringRoom = this.scanner.nextInt();

            System.out.print("Ingrese el link de la reunion: ");
            String mentoringMeetingLink = this.scanner.next();

            System.out.println("*** MATERIAS DISPONIBLES ***");

            List<Course> courses = this.allCoursesSearcher.searchAll();

            for (Course course : courses) {
                System.out.printf("Id: %d, Nombre: %s, Codigo: %s, Año: %d, Semestre: %d, Módulo: %d, Créditos: %d\n",
                        course.getId(), course.getName(), course.getCode(), course.getYear(), course.getSemester(), course.getModule(), course.getCredits());
            }

            System.out.print("Ingrese el codigo de la materia: ");
            String courseCode = this.scanner.next();

            Mentoring mentoring = this.mentoringCreator.create(mentoringName, mentoringModality, mentoringRoom, mentoringMeetingLink, mentorTuition, courseCode);

            System.out.println("¡Tutoria registrada exitosamente!");

            System.out.printf("Id: %d, Nombre: %s, Modalidad: %s, Sala: %d, Link de Reunión: %s\n",
                    mentoring.getMentoringId(), mentoring.getName(), mentoring.getModality(), mentoring.getRoom(), mentoring.getMeetingLink());
        } catch (Exception e) {
            System.out.println("Error al crear la tutoria: " + e.getMessage());
        }
    }
}
