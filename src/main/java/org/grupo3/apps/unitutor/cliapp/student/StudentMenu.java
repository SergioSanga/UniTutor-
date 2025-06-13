package org.grupo3.apps.unitutor.cliapp.student;

import org.grupo3.contexts.unitutor.course.application.AllCoursesSearcher;
import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.course.infrastructure.MySQLCourseRepository;
import org.grupo3.contexts.unitutor.mentoring.application.AllMentoringSearcher;
import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;
import org.grupo3.contexts.unitutor.mentoring.infrastructure.MySQLMentoringRepository;
import org.grupo3.contexts.unitutor.student.domain.StudentRepository;
import org.grupo3.contexts.unitutor.student.infrastructure.MySQLStudentRepository;
import org.grupo3.contexts.unitutor.student_mentoring.application.StudentMentoringCreator;
import org.grupo3.contexts.unitutor.student_mentoring.infrastructure.MySQLStudentMentoringRepository;
import org.grupo3.contexts.unitutor.student_course.application.StudentCourseCreator;
import org.grupo3.contexts.unitutor.student_course.infrastructure.MySQLStudentCourseRepository;

import java.util.Scanner;
import java.util.List;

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
        try {
            System.out.println("***INSCRIBIRSE EN UNA MATERIA***");

            System.out.print("Por favor, ingrese su legajo como estudiante: ");
            String studentRecord = this.scanner.next();

            System.out.println("*** MATERIAS DISPONIBLES ***");

            List<Course> courses = this.allCoursesSearcher.searchAll();

            for (Course course : courses) {
                System.out.printf("ID: %d, Nombre: %s, Codigo: %s, Año: %d, Modulo: %d, Semestre: %d, Creditos: %d \n",
                        course.getId(), course.getName(), course.getCode(), course.getYear(), course.getModule(), course.getSemester(), course.getCredits());
            }

            System.out.print("Por favor, ingrese el ID de la materia en la que desea registrarse: ");
            int courseId = this.scanner.nextInt();

            this.studentCourseCreator.create(studentRecord, courseId);

            System.out.println("¡Te has inscripto en la materia exitosamente!");

        } catch (Exception e) {
            System.out.println("Ha ocurrido un error" + e.getMessage());
        }
    }

    public void createStudentMentoring() {
        try {
            System.out.println("***INSCRIBIRSE EN UNA TUTORIA***");

            System.out.print("Por favor, ingrese su legajo como estudiante: ");
            String studentRecord = this.scanner.next();

            System.out.println("*** TUTORIAS DISPONIBLES ***");
            List<Mentoring> mentorings = this.allMentoringSearcher.searchAll();

            for (Mentoring mentoring : mentorings) {
                System.out.printf("ID: %d, Nombre: %s, Modalidad: %s, Sala: %d, Link de la reunion: %s\n",
                        mentoring.getMentoringId(), mentoring.getName(), mentoring.getModality(), mentoring.getRoom(), mentoring.getMeetingLink());
            }

            System.out.print("Por favor, ingrese el ID de la tutoría a la que desea agendarse: ");
            int mentoringId = this.scanner.nextInt();

            this.studentMentoringCreator.create(studentRecord, mentoringId);

            System.out.println("¡Te has agendado en la tutoria exitosamente!");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error: " + e.getMessage());
        }
    }
}
