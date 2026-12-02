package it.unicam.cs.mpgc.rpg130402;

import it.unicam.cs.mpgc.rpg130402.gui.GiocoGui;
import javafx.application.Application;

/**
 * Avvia il gioco con la finestra JavaFX (la console resta in {@link Main}).
 * Il main sta in una classe che non estende Application:
 * senza module-info, con JavaFX sul classpath,
 * una classe Application non si può avviare direttamente.
 */
public class MainGui {

    public static void main(String[] args) {
        Application.launch(GiocoGui.class, args);
    }
}
