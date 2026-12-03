#  Battle of the Brigata

Gioco di ruolo in Java ambientato nella cucina di un piccolo ristorante.
Si parte da Commis, si cucinano i piatti dei tavoli scegliendo le mosse e si sale di grado fino a Chef.
Se si supera l'ispettore Michelin il ristorante diventa stellato; se si perdono tutte le vite è game over.

## Come eseguire il progetto

### Prerequisiti
- Java 25
- Gradle è incluso nel progetto (wrapper)

### Istruzioni
```bash
git clone https://github.com/lucacorvatta0004/Esame-RPG-Java.git
cd Esame-RPG-Java
```

### Build
```bash
./gradlew build
```

### Esecuzione
```bash
./gradlew run
```

Su Windows: `gradlew.bat build` e `gradlew.bat run`.
C'è anche la versione da terminale: si avvia `Main` da IntelliJ. Il salvataggio è in `salvataggio.json`.

## Uso di strumenti di AI

All'inizio ho usato Gemini per costruire l'idea del gioco e capire meglio il funzionamento di una cucina. Poi sono passato a Claude: in chat abbiamo organizzato il lavoro in più sessioni, creando una vera e propria scaletta di lavoro. Ho anche utilizzato l'AI di Claude Code per scrivere metodi semplici così da risparmiare tempo e, prima di ogni commit, ricontrollavo tutto con Claude per individuare e correggere eventuali errori.
Le regole del gioco le ho decise io (gradi, mosse, vite, attrezzi, ispettore Michelin, finale), così come la scelta di JavaFX e le schermate.
Ho provato il gioco dopo ogni modifica, approvato o corretto le proposte e fatto io tutti i commit.

Dettagli nella Wiki, pagina "Uso dell'AI".