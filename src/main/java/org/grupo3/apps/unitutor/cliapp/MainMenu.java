package org.grupo3.apps.unitutor.cliapp;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MainMenu {
    private final Scanner scanner;
    private Map<Integer, String> actions;

    private MainMenu(Scanner scanner, Map<Integer, String> actions) {
        this.scanner = scanner;
        this.actions = actions;
    }

    public static MainMenu create() {
        Map<Integer, String> actions = new HashMap<>();

        actions.put(1, "CREATE-MNT");
        actions.put(2, "CREATE-CRS");
        actions.put(3, "CREATE-STD");
        actions.put(4, "SEARCH-ALL-CRS");
        actions.put(5, "SEARCH-ALL-MNTRNG");

        return new MainMenu(new Scanner(System.in), actions);
    }

    public void display() {
        int option;
        do {
            System.out.println("1. Crear tutor");
            System.out.println("2. Crear materia");
            System.out.println("3. Crear estudiante");
            System.out.println("4. Buscar todas las materias");
            System.out.println("5. Buscar todas las tutorías");
            System.out.print("Elija una opción (finaliza con 0): ");

            option = this.scanner.nextInt();

            if (option == 0) {
                System.out.println("Adiós. Gracias por utilizar UniTutor.");
            } else {
                String action = this.actions.get(option);

                if (!(action == null)) {
                    if (action.equals("CREATE-MNT")) {
                        System.out.println("Llamar a mentorCreator.create()");
                    }
                    if (action.equals("CREATE-CRS")) {
                        System.out.println("Llamar a courseCreator.create()");
                    }
                    if (action.equals("CREATE-STD")) {
                        System.out.println("Llamar a studentCreator.create()");
                    }
                    if (action.equals("SEARCH-ALL-CRS")) {
                        System.out.println("Llamar a allCoursesSearcher.searchAll()");
                    }
                    if (action.equals("SEARCH-ALL-MNTRNG")) {
                        System.out.println("Llamar a allMentoringsSearcher.searchAll()");
                    }
                } else {
                    System.out.println("Opción inválida. Intente nuevamente.");
                }
            }
        } while (option != 0);
    }
}