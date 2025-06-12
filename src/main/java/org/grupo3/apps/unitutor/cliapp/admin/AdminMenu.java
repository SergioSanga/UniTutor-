package org.grupo3.apps.unitutor.cliapp.admin;

import org.grupo3.contexts.unitutor.course.application.CourseCreator;
import org.grupo3.contexts.unitutor.course.domain.Course;
import org.grupo3.contexts.unitutor.course.infrastructure.MySQLCourseRepository;
import org.grupo3.contexts.unitutor.mentor.application.MentorCreator;
import org.grupo3.contexts.unitutor.mentor.domain.Mentor;
import org.grupo3.contexts.unitutor.mentor.infrastructure.MySQLMentorRepository;
import org.grupo3.contexts.unitutor.student.application.StudentCreator;
import org.grupo3.contexts.unitutor.student.domain.Student;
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
        try {
            System.out.println("***CREAR UN TUTOR***");

            System.out.print("Ingrese nombre: ");
            String mentorName = this.scanner.next();

            System.out.print("Ingrese apellido: ");
            String mentorSurname = this.scanner.next();

            System.out.print("Ingrese email: ");
            String mentorEmail = this.scanner.next();

            System.out.print("Ingrese matricula: ");
            String mentorTuition = this.scanner.next();

            Mentor mentor = this.mentorCreator.create(
                    mentorName, mentorSurname, mentorEmail, mentorTuition);

            System.out.println("Tutor registrado exitosamente!");

            System.out.printf("Id: %d, Nombre: %s, Apellido: %s, Email: %s, Matrícula: %s, Fecha de Registro: %s\n",
                    mentor.getMentorID(), mentor.getName(), mentor.getSurname(), mentor.getEmail(), mentor.getTuition(), mentor.getRegistrationDate().toString());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void createCourse() {
        try {
            System.out.println("***CREAR UNA MATERIA***");

            System.out.print("Ingrese el nombre de la materia: ");
            String name = this.scanner.next();

            System.out.print("Ingrese el código de la materia (formato ABC123): ");
            String code = this.scanner.next();

            System.out.print("Ingrese el año en que se cursa (>= 2025): ");
            int year = this.scanner.nextInt();

            System.out.print("Ingrese el módulo (>= 1): ");
            int module = this.scanner.nextInt();

            System.out.print("Ingrese el semestre (1 o 2): ");
            int semester = this.scanner.nextInt();

            System.out.print("Ingrese la cantidad de créditos (>= 1): ");
            int credits = this.scanner.nextInt();

            Course course = this.courseCreator.create(name, code, year, module, semester, credits);

            System.out.println("Materia registrada exitosamente!");
            System.out.printf(
                    "Nombre: %s, Código: %s, Año: %d, Módulo: %d, Semestre: %d, Créditos: %d\n",
                    course.getName(),
                    course.getCode(),
                    course.getYear(),
                    course.getModule(),
                    course.getSemester(),
                    course.getCredits()
            );

        } catch (Exception e) {
            System.out.println("Error al crear la materia: " + e.getMessage());
        }
    }


    public void createStudent() {
        try {
            System.out.println("***CREAR UN ESTUDIANTE***");

            System.out.print("Ingrese nombre: ");
            String studentName = this.scanner.next();

            System.out.print("Ingrese apellido: ");
            String studentSurname = this.scanner.next();

            System.out.print("Ingrese email: ");
            String studentEmail = this.scanner.next();

            System.out.print("Ingrese el legajo: ");
            String studentRecord = this.scanner.next();

            Student student = this.studentCreator.create(studentName, studentSurname, studentEmail, studentRecord);

            System.out.println("Estudiante registrado exitosamente!");

            System.out.printf("Id: %d, Nombre: %s, Apellido: %s, Email: %s, Legajo: %s, Fecha de Registro: %s\n",
                    student.getStudentId(), student.getName(), student.getSurname(), student.getEmail(), student.getRecord(), student.getRegistrationDate().toString());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
