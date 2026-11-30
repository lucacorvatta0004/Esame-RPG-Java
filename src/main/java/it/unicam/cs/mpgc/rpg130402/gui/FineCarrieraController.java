package it.unicam.cs.mpgc.rpg130402.gui;

import it.unicam.cs.mpgc.rpg130402.model.Chef;
import it.unicam.cs.mpgc.rpg130402.model.EsitoServizio;
import it.unicam.cs.mpgc.rpg130402.persistence.RepositoryPartita;
import it.unicam.cs.mpgc.rpg130402.persistence.SalvataggioException;
import it.unicam.cs.mpgc.rpg130402.ui.MessaggiDiFineCarriera;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

/**
 * Il controller della schermata di fine carriera (fine-carriera.fxml), dopo un game over o la vittoria:
 * l'ispettore svelato, se c'era, il risultato e la cancellazione del salvataggio, come in console.
 * I testi sono gli stessi della console, presi da {@link MessaggiDiFineCarriera}.
 */
public class FineCarrieraController {
    private static final String ROSSO = "#c62828";

    @FXML
    private Label ispettore;
    @FXML
    private Label risultato;
    @FXML
    private Label salvataggio;

    /** Mostra come è finita la carriera; la riga dell'ispettore solo se in questo servizio c'era. */
    public void inizializza(EsitoServizio esito, Chef chef) {
        esito.tavoloDellIspettore().ifPresent(tavolo -> {
            ispettore.setText(MessaggiDiFineCarriera.ispettore(tavolo));
            ispettore.setManaged(true);
            ispettore.setVisible(true);
        });
        risultato.setText(MessaggiDiFineCarriera.risultato(esito.statoCarriera(), chef));
    }

    /** Come in console: la carriera è finita e il salvataggio si cancella; se non si riesce, il motivo in rosso. */
    public void chiudiCarriera(RepositoryPartita repository) {
        try {
            repository.elimina();
            salvataggio.setText(MessaggiDiFineCarriera.salvataggioChiuso());
        } catch (SalvataggioException e) {
            salvataggio.setText(MessaggiDiFineCarriera.erroreCancellazione(e.getMessage()));
            salvataggio.setTextFill(Color.web(ROSSO));
        }
    }

    @FXML
    private void esci() {
        Platform.exit();
    }
}
