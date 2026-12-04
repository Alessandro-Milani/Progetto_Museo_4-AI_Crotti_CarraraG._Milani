package Museo;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;
import java.time.Year;

public class Museo {

    //DATA PERSONALIZZ trovabile dalla doc. LocalDateTime var = LocalDateTime.of(2026,6,20,15,w30);
    public static void main(String[] args) {

        ArrayList<Sala> listaSale = new ArrayList<>();
        ArrayList<Evento> EventiGiornata = new ArrayList<>();

        Log Registro = new Log();
        int Scelta_Sala = -1;
        int Scelta_Opera = -1;
        LocalDateTime inizio = LocalDateTime.now();
        LocalDateTime tempoAttuale = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime fineTurno = inizio.plusDays(30);
        boolean esci = false;
        Random random = new Random();

        final String RESET = "\u001B[0m";
        final String ROSSO = "\u001B[31m";
        final String VERDE = "\u001B[32m";
        final String CIANO = "\u001B[36m";

        //CREAZIONE OGG
        try {
            Autore leonardo = new Autore("Leonardo da Vinci", PrimaODopoCristo.Dopo_Cristo, 1452, 1519);
            Autore michelangelo = new Autore("Michelangelo Buonarroti", PrimaODopoCristo.Dopo_Cristo, 1475, 1564);
            Autore caravaggio = new Autore("Caravaggio", PrimaODopoCristo.Dopo_Cristo, 1571, 1610);


            Opera gioconda = new Opera(Year.of(1503), leonardo, "Francia", TipoOpera.Dipinto,
                    "La Gioconda", "OP-001", TipoCorrente.RINASCIMENTO, 100);
            Opera cenacolo = new Opera(Year.of(1498), leonardo, "Milano", TipoOpera.affresco,
                    "L'Ultima Cena", "OP-002", TipoCorrente.RINASCIMENTO, 100);
            Opera vitruviano = new Opera(Year.of(1490), leonardo, "Venezia", TipoOpera.incisione,
                    "L'Uomo vitruviano", "OP-003", TipoCorrente.RINASCIMENTO, 100);

            Opera david = new Opera(Year.of(1504), michelangelo, "Firenze", TipoOpera.scultura,
                    "David", "OP-004", TipoCorrente.RINASCIMENTO, 100);
            Opera pieta = new Opera(Year.of(1499), michelangelo, "Citta' del Vaticano", TipoOpera.scultura,
                    "Pieta'", "OP-005", TipoCorrente.RINASCIMENTO, 100);
            Opera tondoDoni = new Opera(Year.of(1507), michelangelo, "Firenze", TipoOpera.Dipinto,
                    "Tondo Doni", "OP-006", TipoCorrente.RINASCIMENTO, 100);

            Opera canestra = new Opera(Year.of(1599), caravaggio, "Milano", TipoOpera.Dipinto,
                    "Canestra di frutta", "OP-007", TipoCorrente.BAROCCO, 100);
            Opera vocazione = new Opera(Year.of(1600), caravaggio, "Roma", TipoOpera.Dipinto,
                    "Vocazione di San Matteo", "OP-008", TipoCorrente.BAROCCO, 100);
            Opera medusa = new Opera(Year.of(1597), caravaggio, "Firenze", TipoOpera.Dipinto,
                    "Medusa", "OP-009", TipoCorrente.BAROCCO, 100);


            Sala sala1 = new Sala(1, 5);
            Sala sala2 = new Sala(2, 5);
            Sala sala3 = new Sala(3, 5);

            sala1.aggiungiOpera(gioconda);
            sala1.aggiungiOpera(cenacolo);
            sala1.aggiungiOpera(vitruviano);

            sala2.aggiungiOpera(david);
            sala2.aggiungiOpera(pieta);
            sala2.aggiungiOpera(tondoDoni);

            sala3.aggiungiOpera(canestra);
            sala3.aggiungiOpera(vocazione);
            sala3.aggiungiOpera(medusa);

            listaSale.add(sala1);
            listaSale.add(sala2);
            listaSale.add(sala3);

        } catch (IllegalArgumentException e) {
            IO.println(ROSSO+"Hai fatto un errorino da qualche parte nell'inizializzazione delle opere"+RESET);
        }

        //INIZIO PROG E FINE INIZZ
// OGNI X EVENTO PORTA AVANTI DI x ore e facendo S--_> avanti 12 ore


        //AGGIUNGERE A LOF INIZIO PROGRAMMA



            while (tempoAttuale.isBefore(fineTurno) && esci == false) {


                boolean passato = false;

                IO.println(CIANO+"\nBENVENUTO NEL PROGRAMMA GESTIONALE DEL MUSEO"+RESET);

                while (passato == false && esci == false) {

                    IO.print(" \n ORARIO " + tempoAttuale.format(formatter) + "   \n ");

                    String scelta = IO.readln("1) Visualizzare Sale e Contenuto \n 2) Vedere tutti gli eventi caricati dall'avvio del programma \n 3) far passare il tempo  \n 4) Cerca opera per nome \n 0) ESCI \n Cosa vuoi fare? ").trim();

                    if (scelta.equals("1")){
                        boolean UscitaSelezione = false;
                        int Num_sale = listaSale.size();

                        while (!UscitaSelezione) {
                            IO.println("\n");
                            for (int i = 0; i < Num_sale; i++) {
                                IO.println(listaSale.get(i));
                            }
                            try {
                                Scelta_Sala = Integer.parseInt(IO.readln("Quale sala scegli? (0 per uscire) "));

                            }catch (IllegalArgumentException e){

                                IO.println(ROSSO + "Errore di inserimento"+ RESET);
                                //PARTE DA RIVEDERE
                            }
                            if (Scelta_Sala==0){ UscitaSelezione =true;}

                            else if (Scelta_Sala < 1 || Scelta_Sala > Num_sale) {

                                IO.println("Sala inesistente");

                            } else {

                                Sala Sala_Scelta = listaSale.get(Scelta_Sala - 1);
                                ArrayList<Opera> opere = Sala_Scelta.getOpere();

                                if (opere.isEmpty()) {

                                    IO.println("Nessuna opera in questa sala");

                                } else {

                                    String Azione = "";

                                    while (!Azione.equals("0")) {
                                        IO.println("\n");

                                        // Stampo le opere della sala (senza gradazione)
                                        IO.println("--------- OPERE SALA " + Sala_Scelta.getN_sala() + " ---------");
                                        for (int i = 0; i < opere.size(); i++) {
                                            IO.println((i + 1) + " - " + opere.get(i));
                                        }

                                        IO.println("\n1 - Visualizza nel dettaglio un'opera");
                                        IO.println("2 - Restaura un'opera");
                                        IO.println("0 - Torna al menu");
                                        Azione = IO.readln("Cosa vuoi fare? ");

                                        if (Azione.equals("1") || Azione.equals("2")) {

                                            try {
                                                Scelta_Opera = Integer.parseInt(IO.readln("Quale opera? "));

                                            } catch (IllegalArgumentException e){ IO.println(ROSSO+ "Errore di inserimento"+ RESET);
                                            continue;}


                                            if (Scelta_Opera < 1 || Scelta_Opera > opere.size()) {

                                                IO.println("Opera inesistente");

                                            } else {

                                                Opera Opera_Scelta = opere.get(Scelta_Opera - 1);

                                                if (Azione.equals("1")) {

                                                    // DETTAGLIO: qui si vede anche la gradazione
                                                    IO.println("\n--------- DETTAGLIO OPERA ---------");
                                                    IO.println("ID:          " + Opera_Scelta.getIdOpera());
                                                    IO.println("Titolo:      " + Opera_Scelta.getTitolo());
                                                    IO.println("Autore:      " + Opera_Scelta.getAutore());
                                                    IO.println("Anno:        " + Opera_Scelta.getAnno());
                                                    IO.println("Tipologia:   " + Opera_Scelta.getTipologia());
                                                    IO.println("Corrente:    " + Opera_Scelta.getCorrente());
                                                    IO.println("Provenienza: " + Opera_Scelta.getProvenienza());
                                                    IO.println("Gradazione:  " + Opera_Scelta.getGradazione() + "/100");
                                                    IO.println("-----------------------------------");

                                                } else if (Azione.equals("2")) {

                                                    Evento restauro = new Evento("Restauro", java.time.LocalDateTime.now(), java.time.LocalDateTime.now());
                                                    restauro.Restauro(Opera_Scelta);
                                                    IO.println(VERDE + "Opera \"" + Opera_Scelta.getTitolo() + "\" restaurata!"+ RESET);

                                                }
                                            }

                                        } else if (!Azione.equals("0")) {
                                            IO.println("Scelta non valida");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (scelta.equals("2")) {
                        IO.println("\n ------ REGISTRO ------ \n");
                        IO.println(Registro.toString());


                    }

                    if (scelta.equals("3")) {

                        String ore_passate_str = IO.readln("quante ore vuoi fare passare da 1 a 24?  ");
                        int ore_passate = Integer.parseInt(ore_passate_str);
                        IO.println("\n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n");
                        IO.println("-----------------------RIASSUNTO DELLE ORE----------------------- \n");

                        if (ore_passate >= 1 && ore_passate <= 24) {
                            passato = true;

                            for (int i = 0; i < ore_passate; i++) {

                                int casualitaEvento = random.nextInt(100);
                                if (casualitaEvento >= 1 && casualitaEvento <= 2) {
                                    Evento e1 = new Evento("Incendio", tempoAttuale, tempoAttuale.plusHours(5));
                                    Sala sE=e1.danneggiamento(listaSale);
                                    tempoAttuale = tempoAttuale.plusHours(7);
                                    IO.println(tempoAttuale.format(formatter) + "  EVENTO !!!" + e1.getNome()+" è stata danneggiata la SALA: "+sE.getN_sala()+"    vai a restaurare le sue opere");
                                    EventiGiornata.add(e1);

                                } else if (casualitaEvento >= 3 && casualitaEvento <= 4) {
                                    Evento e2 = new Evento("alluvione", tempoAttuale, tempoAttuale.plusHours(2));
                                   Sala sE= e2.danneggiamento(listaSale);
                                    IO.println(tempoAttuale.format(formatter) + "  EVENTO !!!   " + e2.getNome()+ " è stata danneggiata la SALA: "+ sE.getN_sala()+"    vai a restaurare le sue opere");
                                    tempoAttuale = tempoAttuale.plusHours(2);
                                    EventiGiornata.add(e2);

                                } else if (casualitaEvento >= 5 && casualitaEvento <= 6) {
                                    Evento e3 = new Evento("furto", tempoAttuale, tempoAttuale.plusHours(1));
                                    Opera operaRimossa= e3.rimozione(listaSale);
                                    IO.println(tempoAttuale.format(formatter) + "  EVENTO !!! l'opera: '"+operaRimossa.getTitolo()+"' è stata rimossa per via di un " + e3.getNome());
                                    tempoAttuale = tempoAttuale.plusHours(1);
                                    EventiGiornata.add(e3);


                                } else {
                                    IO.println(tempoAttuale.format(formatter) + "   -");
                                }

                                tempoAttuale = tempoAttuale.plusHours(1);



                            }

                            for (int j = 0; j < EventiGiornata.toArray().length; j++) {

                                Evento ogg = EventiGiornata.get(j);
                                Registro.AggiungiEvento(ogg.getNome(), ogg.getInizio());

                            }



                        } else {
                            IO.println("LE ORE DEVONO ESSERE COMPRESE TRA 1 e 24");
                        }
                        IO.println("\n----------------------------------------------------------------- \n");
                    }

                    if (scelta.equals("4")) {

                        String operaDaCercare=IO.readln("Che opera vuoi cercare? (inserisci il nome) ").toLowerCase().trim();
                        boolean trovata=false;
                        for (int i = 0; i < listaSale.size(); i++) {
                            Sala salaDaScorrere = listaSale.get(i);
                            try {
                                Opera operaSelezionata = salaDaScorrere.cercaOpera(operaDaCercare);
                                trovata=true;
                                IO.println(operaSelezionata.toString());

                            }catch (IllegalArgumentException e){};

                        }
                        if (trovata==false){IO.println("NON c'è l'opera che stai cercando nel museo");}
                        else {IO.println(operaDaCercare);}

                    }
                    if (scelta.equals("0")) {
                        IO.print("GRAZIE PER AVER USATO IL NOSTRO PROGRAMMA");
                        esci = true;

                    }
                }

            }//FINE CICLO SI



    }//FINE TURNO


}