package org.grupo3.apps.unitutor.cliapp.mentor;

import org.grupo3.contexts.unitutor.course.application.AllCoursesSearcher;
import org.grupo3.contexts.unitutor.course.application.ByCodeCourseFinder;
import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.mentor.application.ByTuitionMentorFinder;
import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentoring.application.MentoringCreator;
import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;

import java.util.Scanner;

public class MentorMenu {
    private final Scanner scanner;
    private final ByTuitionMentorFinder byTuitionMentorFinder;
    private final AllCoursesSearcher allCoursesSearcher;
    private final ByCodeCourseFinder byCodeCourseFinder;
    private final MentoringCreator mentoringCreator;

    public MentorMenu(Scanner scanner, ByTuitionMentorFinder byTuitionMentorFinder, AllCoursesSearcher allCoursesSearcher, ByCodeCourseFinder byCodeCourseFinder, MentoringCreator mentoringCreator) {
        this.scanner = scanner;
        this.byTuitionMentorFinder = byTuitionMentorFinder;
        this.allCoursesSearcher = allCoursesSearcher;
        this.byCodeCourseFinder = byCodeCourseFinder;
        this.mentoringCreator = mentoringCreator;
    }

    public void createMentoring() {
        try {
            System.out.println("***CREAR UNA TUTORIA***");

            scanner.nextLine();

            System.out.print("Ingrese la matricula del tutor: ");
            String mentorTuition = this.scanner.nextLine();

            Mentor mentor = this.byTuitionMentorFinder.findByTuition(mentorTuition);

            System.out.println("*** MATERIAS DISPONIBLES ***");

            for (Course course : this.allCoursesSearcher.searchAll()) {
                System.out.printf("Id: %d, Nombre: %s, Codigo: %s, Año: %d, Semestre: %d, Módulo: %d, Créditos: %d\n",
                        course.getId(), course.getName(), course.getCode(), course.getYear(), course.getSemester(), course.getModule(), course.getCredits());
            }

            System.out.print("Ingrese el codigo de la materia: ");
            String courseCode = this.scanner.nextLine();

            Course course = this.byCodeCourseFinder.findCourseByCode(courseCode);

            System.out.print("Ingrese el nombre de la tutoria: ");
            String mentoringName = this.scanner.nextLine();

            System.out.print("Ingrese la modalidad: ");
            String mentoringModality = this.scanner.nextLine();

            System.out.print("Ingrese el numero de sala: ");
            Integer mentoringRoom = Integer.parseInt(this.scanner.nextLine());

            System.out.print("Ingrese el link de la reunion: ");
            String mentoringMeetingLink = this.scanner.nextLine();

            Mentoring mentoring = this.mentoringCreator.create(mentoringName, mentoringModality, mentoringRoom, mentoringMeetingLink, mentor.getMentorID(), course.getId());

            System.out.println("¡Tutoria registrada exitosamente!");

            System.out.printf("Id: %d, Nombre: %s, Modalidad: %s, Sala: %d, Link de Reunión: %s, Tutor: %s, Materia: %s\n",
                    mentoring.getMentoringId(), mentoring.getName(), mentoring.getModality(), mentoring.getRoom(), mentoring.getMeetingLink(), mentor.getName(), course.getName());
        } catch (Exception e) {
            System.out.println("Error al crear la tutoria: " + e.getMessage());
        }
    }
}
