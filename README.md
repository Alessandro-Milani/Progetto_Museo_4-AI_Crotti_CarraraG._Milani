# Progetto Museo — Sistema Gestionale in Java

Applicazione gestionale ad oggetti sviluppata in **Java** per l'organizzazione e la catalogazione delle sale, delle opere d'arte, degli autori e degli eventi di un museo.

## Descrizione

Il progetto modella la struttura completa di un museo attraverso la programmazione orientata agli oggetti, includendo sistemi di validazione degli input e tracciamento delle operazioni (log).

### Funzionalità principali
- **Gestione Opere e Autori:** catalogazione delle opere (`Opera`) con classificazione per tipologia (`TipoOpera`), corrente artistica (`TipoCorrente`), periodo storico (`PrimaODopoCristo`) e associazione al relativo `Autore`.
- **Organizzazione degli Spazi:** suddivisione ed esposizione delle opere all'interno delle diverse sale (`Sala`) del museo (`Museo`).
- **Gestione Eventi:** pianificazione e amministrazione di mostre o iniziative tramite la classe `Evento`.
- **Validazione e Logging:** controllo dedicato sull'integrità dei dati inseriti (`Controlli_Int`, `Controlli_String`, `Controlli_Year`) e registrazione delle attività tramite `Log`.

## Struttura del Repository

Il codice sorgente si trova all'interno del package `Museo` (`Proetto museo/src/Museo/`):

- `Museo.java` — Classe principale di gestione e coordinamento del sistema.
- `Sala.java`, `Opera.java`, `Autore.java`, `Evento.java` — Entità principali del dominio museale.
- `TipoOpera.java`, `TipoCorrente.java`, `PrimaODopoCristo.java` — Classi/enumerazioni per la classificazione delle opere.
- `Controlli_Int.java`, `Controlli_String.java`, `Controlli_Year.java` — Classi di utilità per la validazione degli input.
- `Log.java` — Gestione del registro eventi/operazioni.

## Come eseguire il progetto

1. Clona o scarica questo repository sul tuo computer.
2. Apri la cartella del progetto con **IntelliJ IDEA** (o un altro IDE compatibile con Java).
3. Assicurati che sia configurato un **Java Development Kit (JDK)** (consigliato JDK 17 o superiore).
4. Individua la classe contenente il metodo `main` (es. `Museo.java`) ed eseguila.

## Tecnologie utilizzate

- **Linguaggio:** Java (OOP)
- **IDE:** IntelliJ IDEA

## Autori

Progetto realizzato da:
- **Alessandro Milani** — [@Alessandro-Milani](https://github.com/Alessandro-Milani)
- **Alessio Crotti** — [@crottialessio](https://github.com/crottialessio)
- **Gabriel Carrara** — [@Joversa1](https://github.com/Joversal1)
