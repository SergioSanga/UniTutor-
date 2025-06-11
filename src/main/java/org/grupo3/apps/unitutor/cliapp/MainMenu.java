package org.grupo3.apps.unitutor.cliapp;

import org.grupo3.apps.unitutor.cliapp.admin.AdminMenu;
import org.grupo3.apps.unitutor.cliapp.mentor.MentorMenu;
import org.grupo3.apps.unitutor.cliapp.student.StudentMenu;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainMenu {
    private final Scanner scanner;
    private final Map<Integer, String> actions;
    private final AdminMenu adminMenu;
    private final MentorMenu mentorMenu;
    private final StudentMenu studentMenu;

    private MainMenu(Scanner scanner, Map<Integer, String> actions) {
        this.scanner = scanner;
        this.actions = actions;
        this.adminMenu = new AdminMenu(this.scanner);
        this.mentorMenu = new MentorMenu(this.scanner);
        this.studentMenu = new StudentMenu(this.scanner);
    }

    public static MainMenu create() {
        Map<Integer, String> actions = new HashMap<>();

        actions.put(1, "CREATE-MNT");
        actions.put(2, "CREATE-CRS");
        actions.put(3, "CREATE-STD");
        actions.put(4, "CREATE-MNTRNG");
        actions.put(5, "CREATE-STD-CRS");
        actions.put(6, "CREATE-STD-MTRNG");

        return new MainMenu(new Scanner(System.in), actions);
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

            if (option == 0) {
                System.out.println("Adiós. Gracias por utilizar UniTutor.");
            } else {
                String action = this.actions.get(option);

                if (!(action == null)) {
                    if (action.equals("CREATE-MNT")) {
                        adminMenu.createMentor();
                    }
                    if (action.equals("CREATE-CRS")) {
                        adminMenu.createCourse();
                    }
                    if (action.equals("CREATE-STD")) {
                        adminMenu.createStudent();
                    }
                    if (action.equals("CREATE-MNTRNG")) {
                        mentorMenu.createMentoring();
                    }
                    if (action.equals("CREATE-STD-CRS")) {
                        studentMenu.createStudentCourse();
                    }
                    if (action.equals("CREATE-STD-MNTRNG")) {
                        studentMenu.createStudentMentoring();
                    }
                } else {
                    System.out.println("Opción inválida. Intente nuevamente.");
                }
            }
        } while (option != 0);
    }
}
