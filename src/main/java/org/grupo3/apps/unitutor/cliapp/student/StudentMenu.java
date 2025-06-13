package org.grupo3.apps.unitutor.cliapp.student;

import org.grupo3.contexts.unitutor.course.application.AllCoursesSearcher;
import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.mentoring.application.AllMentoringSearcher;
import org.grupo3.contexts.unitutor.mentoring.domain.Mentoring;
import org.grupo3.contexts.unitutor.student.application.ByRecordStudentFinder;
import org.grupo3.contexts.unitutor.student.domain.Student;
import org.grupo3.contexts.unitutor.student_mentoring.application.StudentMentoringCreator;
import org.grupo3.contexts.unitutor.student_course.application.StudentCourseCreator;

import java.util.Scanner;

public class StudentMenu {
    private final Scanner scanner;
    private final AllCoursesSearcher allCoursesSearcher;
    private final ByRecordStudentFinder byRecordStudentFinder;
    private final StudentCourseCreator studentCourseCreator;
    private final AllMentoringSearcher allMentoringSearcher;
    private final StudentMentoringCreator studentMentoringCreator;

    public StudentMenu(Scanner scanner, AllCoursesSearcher allCoursesSearcher, ByRecordStudentFinder byRecordStudentFinder, StudentCourseCreator studentCourseCreator, AllMentoringSearcher allMentoringSearcher, StudentMentoringCreator studentMentoringCreator) {
        this.scanner = scanner;
        this.allCoursesSearcher = allCoursesSearcher;
        this.byRecordStudentFinder = byRecordStudentFinder;
        this.studentCourseCreator = studentCourseCreator;
        this.allMentoringSearcher = allMentoringSearcher;
        this.studentMentoringCreator = studentMentoringCreator;
    }

    public void createStudentCourse() {
        try {
            System.out.println("***INSCRIBIRSE EN UNA MATERIA***");

            System.out.print("Por favor, ingrese su legajo como estudiante: ");
            String studentRecord = this.scanner.next();

            Student student = byRecordStudentFinder.findByRecord(studentRecord);

            System.out.println("*** MATERIAS DISPONIBLES ***");

            for (Course course : this.allCoursesSearcher.searchAll()) {
                System.out.printf("ID: %d, Nombre: %s, Codigo: %s, Año: %d, Modulo: %d, Semestre: %d, Creditos: %d \n",
                        course.getId(), course.getName(), course.getCode(), course.getYear(), course.getModule(), course.getSemester(), course.getCredits());
            }

            System.out.print("Por favor, ingrese el ID de la materia en la que desea registrarse: ");
            int courseId = this.scanner.nextInt();

            this.studentCourseCreator.create(student.getStudentId(), courseId);

            System.out.println("¡Te has inscripto en la materia exitosamente!");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error: " + e.getMessage());
        }
    }

    public void createStudentMentoring() {
        try {
            System.out.println("***INSCRIBIRSE EN UNA TUTORIA***");

            System.out.print("Por favor, ingrese su legajo como estudiante: ");
            String studentRecord = this.scanner.next();

            Student student = byRecordStudentFinder.findByRecord(studentRecord);

            System.out.println("*** TUTORIAS DISPONIBLES ***");

            for (Mentoring mentoring : this.allMentoringSearcher.searchAll()) {
                System.out.printf("ID: %d, Nombre: %s, Modalidad: %s, Sala: %d, Link de la reunion: %s\n",
                        mentoring.getMentoringId(), mentoring.getName(), mentoring.getModality(), mentoring.getRoom(), mentoring.getMeetingLink());
            }

            System.out.print("Por favor, ingrese el ID de la tutoría a la que desea agendarse: ");
            int mentoringId = this.scanner.nextInt();

            this.studentMentoringCreator.create(student.getStudentId(), mentoringId);

            System.out.println("¡Te has agendado en la tutoria exitosamente!");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error: " + e.getMessage());
        }
    }
}
