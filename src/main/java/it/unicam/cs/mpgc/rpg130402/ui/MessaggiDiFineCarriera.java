package it.unicam.cs.mpgc.rpg130402.ui;

import it.unicam.cs.mpgc.rpg130402.model.Chef;
import it.unicam.cs.mpgc.rpg130402.model.StatoCarriera;
import it.unicam.cs.mpgc.rpg130402.model.Tavolo;

/**
 * I messaggi di fine carriera: l'ispettore svelato, come è finita e il salvataggio cancellato.
 * Sono scritti in un solo punto, così la console e la GUI dicono le stesse cose con le stesse parole.
 * Le regole su come finisce la carriera stanno nel model (vedi {@link StatoCarriera}): qui ci sono solo i testi.
 */
public final class MessaggiDiFineCarriera {

    private MessaggiDiFineCarriera() {
    }

    /** Il tavolo dove era seduto l'ispettore Michelin, svelato solo a fine carriera. */
    public static String ispettore(Tavolo tavolo) {
        return "Al tavolo " + tavolo.getNumero() + " c'era l'ispettore della guida Michelin in incognito";
    }

    /**
     * Il risultato della carriera: vittoria o uno dei due game over.
     *
     * @throws IllegalStateException se la carriera non è finita
     */
    public static String risultato(StatoCarriera statoCarriera, Chef chef) {
        return switch (statoCarriera) {
            case RISTORANTE_STELLATO -> "VITTORIA! Tutti i suoi piatti sono riusciti e sono arrivati in tempo:\n"
                    + "il ristorante di " + chef.getNome() + " è STELLATO E AUTONOMO. La tua carriera è completa!";
            case BOCCIATO_DALL_ISPETTORE -> "GAME OVER! Con l'ispettore c'è un solo tentativo: niente stella, "
                    + "la carriera finisce qui (" + Testo.conNumero(chef.getReputazione(), "vita rimasta", "vite rimaste") + ").";
            case LICENZIATO -> "GAME OVER! Hai perso tutta la reputazione, sei stato licenziato.";
            case IN_CORSO -> throw new IllegalStateException("La carriera non è finita");
        };
    }

    /** Il salvataggio è stato cancellato. */
    public static String salvataggioChiuso() {
        return "Il salvataggio è chiuso: la prossima volta inizierà una nuova carriera.";
    }

    /** Il salvataggio non si è potuto cancellare: il motivo è il messaggio dell'errore. */
    public static String erroreCancellazione(String motivo) {
        return "ERRORE: impossibile cancellare il salvataggio (" + motivo + ").";
    }
}
