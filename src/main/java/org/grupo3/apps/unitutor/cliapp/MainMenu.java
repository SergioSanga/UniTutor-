package org.grupo3.apps.unitutor.cliapp;

import org.grupo3.apps.unitutor.cliapp.admin.AdminMenu;
import org.grupo3.apps.unitutor.cliapp.mentor.MentorMenu;
import org.grupo3.apps.unitutor.cliapp.student.StudentMenu;
import org.grupo3.contexts.unitutor.course.application.CourseCreator;
import org.grupo3.contexts.unitutor.course.infrastructure.MySQLCourseRepository;
import org.grupo3.contexts.unitutor.mentor.application.MentorCreator;
import org.grupo3.contexts.unitutor.mentor.infrastructure.MySQLMentorRepository;
import org.grupo3.contexts.unitutor.student.application.StudentCreator;
import org.grupo3.contexts.unitutor.student.infrastructure.MySQLStudentRepository;

import java.util.Scanner;

public class MainMenu {
    private final Scanner scanner;
    private final AdminMenu adminMenu;
    private final MentorMenu mentorMenu;
    private final StudentMenu studentMenu;

    public MainMenu(Scanner scanner, AdminMenu adminMenu, MentorMenu mentorMenu, StudentMenu studentMenu) {
        this.scanner = scanner;
        this.adminMenu = adminMenu;
        this.mentorMenu = mentorMenu;
        this.studentMenu = studentMenu;
    }

    public static MainMenu create() {
        Scanner scanner = new Scanner(System.in);

        MentorCreator mentorCreator = new MentorCreator(new MySQLMentorRepository());
        CourseCreator courseCreator = new CourseCreator(new MySQLCourseRepository());
        StudentCreator studentCreator = new StudentCreator(new MySQLStudentRepository());

        AdminMenu adminMenu = new AdminMenu(scanner, mentorCreator, courseCreator, studentCreator);
        MentorMenu mentorMenu = new MentorMenu(scanner);
        StudentMenu studentMenu = new StudentMenu(scanner);

        return new MainMenu(scanner, adminMenu, mentorMenu, studentMenu);
    }

    public void display() {
       int option;
        do {
            System.out.println("1. Crear tutor");
            System.out.println("2. Crear materia");
            System.out.println("3. Crear estudiante");
            System.out.println("4. Crear una tutoría");
            System.out.println("5. Inscribirse en una materia");
            System.out.println("6. Agendar una tutoría");

            System.out.print("Elija una opción (finaliza con 0): ");
            option = this.scanner.nextInt();

            switch (option) {
                case 1:
                    adminMenu.createMentor();
                    break;
                case 2:
                    adminMenu.createCourse();
                    break;
                case 3:
                    adminMenu.createStudent();
                    break;
                case 4:
                    mentorMenu.createMentoring();
                    break;
                case 5:
                    studentMenu.createStudentCourse();
                    break;
                case 6:
                    studentMenu.createStudentMentoring();
                    break;
                case 0:
                    System.out.println("¡Adiós! Gracias por utilizar UniTutor.");
                    break;
                default:
                    System.out.println("Opción incorrecta. Intente nuevamente.");
                    break;
            }
        } while (option != 0);
    }
}
