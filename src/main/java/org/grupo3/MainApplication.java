package org.grupo3;

import org.grupo3.apps.unitutor.cliapp.MainMenu;

/**
 * Grupo 3 - UniTutor
 */
public class MainApplication {
    public static void main(String[] args) {
        MainMenu mainMenu = MainMenu.create();
        mainMenu.display();
    }
}
