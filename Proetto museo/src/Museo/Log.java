package Museo;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;

public class Log {
    private ArrayList<String> RaccoltaEventi;
    private ArrayList<LocalDateTime> RaccoltaOraEventi;

    Log(){
        RaccoltaEventi = new ArrayList<>();
        RaccoltaOraEventi = new ArrayList<>();
    }

    public void AggiungiEvento(String Evento, LocalDateTime OraInizio){
        RaccoltaEventi.add(Evento);
        RaccoltaOraEventi.add(OraInizio);

    }

    @Override
    public String toString (){
        String Testo="";
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        for (int i = 0; i < RaccoltaEventi.toArray().length; i++){
            Testo += "["+RaccoltaOraEventi.get(i).format(formato) + "]: " + RaccoltaEventi.get(i) + "\n";
        }

        return Testo;



    }

}