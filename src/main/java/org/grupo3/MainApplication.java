package org.grupo3;

import org.grupo3.apps.unitutor.cliapp.MainMenu;
import org.grupo3.contexts.shared.infrastructure.ConnectionProvider;

import java.sql.Connection;

/**
 * Grupo 3 - UniTutor
 */
public class MainApplication {
    public static void main(String[] args) {
        Connection connection = ConnectionProvider.getConnection();

        if (!(connection == null)) {
            System.out.println("Successfully connected to MySQL database.");
        }

        MainMenu mainMenu = MainMenu.create();
        mainMenu.display();
    }
}
