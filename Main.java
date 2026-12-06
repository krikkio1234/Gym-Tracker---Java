import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        String nomeFile = "Palestra.txt"; 
        ArrayList<Allenamento> palestra = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        

        try(
            BufferedReader reader = new BufferedReader(new FileReader(nomeFile));
            Scanner scanner = new Scanner(System.in)
        ){

            //CARICAMENTO NELL'ARRAYLIST I DATI DEL FILE
            String riga;
            ArrayList<String> gruppi = new ArrayList<>();
            ArrayList<Esercizio> esercizi = new ArrayList<>();
            int id = 0;
            int serie;
            int ripetizioni;
            LocalDate data = null;
            boolean read = false;
            while((riga = reader.readLine()) != null){
                if(riga.equals("-")){    
                    Allenamento sessione = new Allenamento(id, data, gruppi, esercizi);
                    palestra.add(sessione);
                    gruppi = new ArrayList<>();
                    esercizi = new ArrayList<>();
                    data = null;
                    id = 0;
                    read = false;
                    continue;
                }
                else if(riga.contains(",") || read){
                    String[] gruppiMuscolari = riga.split(",");
                    gruppi = new ArrayList<>();
                    for(int i = 0; i < gruppiMuscolari.length; i++){
                        gruppi.add(gruppiMuscolari[i]);
                    }
                    read = false;
                    continue;
                }
                else if(riga.contains(";")){
                    String divisione[] = riga.split(";");
                    if(divisione[0].matches("\\d+")){
                        id = Integer.parseInt(divisione[0]);
                        data = LocalDate.parse(divisione[1], formatter);
                        read = true;
                    }
                    else{
                        String nomeEsercizio = divisione[0];
                        serie = Integer.parseInt(divisione[1]);
                        ripetizioni = Integer.parseInt(divisione[2]);
                        Esercizio esercizio = new Esercizio(nomeEsercizio, serie, ripetizioni);
                        esercizi.add(esercizio);
                        read = false;
                    }
                }
            }

            //OPZIONI
            boolean repeat = true;
            while(repeat){
                menu();
                int opzione = scanner.nextInt();
                scanner.nextLine();
                System.out.println();
                switch (opzione){

                    //INSERIMENTO ALLENAMENTO
                    case 1 -> {
                        System.out.print("Inserisci la data(dd/MM/yyyy): ");
                        String dataAllenamento = scanner.nextLine();
                        LocalDate dataFormattata;
                        try{
                            dataFormattata = LocalDate.parse(dataAllenamento, formatter);
                        }
                        catch(DateTimeParseException e){
                            System.out.println("Formato data errato.");
                            continue;
                        }
                        
                        System.out.print("Inserisci i muscoli allenati: ");
                        String muscoliAllenati = scanner.nextLine();
                        String divisioneGruppoMuscolare[] = muscoliAllenati.split(" ");
                        
                        ArrayList<String> contenitoreMuscoli = new ArrayList<>();
                        for(int i = 0 ; i < divisioneGruppoMuscolare.length; i++){
                            contenitoreMuscoli.add(divisioneGruppoMuscolare[i]);
                        }

                        System.out.print("Inserisci gli esercizi che hai svolto oggi(separati l'un l'altro da una ','): " );
                        String eserciziSvolti = scanner.nextLine();
                        String divisioneEsercizi[] = eserciziSvolti.split(",");
                        ArrayList<Esercizio> eserciziOggi = new ArrayList<>();
                        for(int i = 0; i < divisioneEsercizi.length; i++){
                            String esPulita = divisioneEsercizi[i].trim();
                            System.out.printf("%d.", i + 1);
                            System.out.println("    " + esPulita);
                            
                            System.out.print("Serie svolte: ");
                            int serieSvolte = scanner.nextInt();
                            
                            System.out.print("Ripetizioni per serie: ");
                            int ripetizioniSerie = scanner.nextInt();
                            
                            scanner.nextLine();

                            Esercizio esercizio = new Esercizio(esPulita, serieSvolte, ripetizioniSerie);
                            eserciziOggi.add(esercizio);
                        }
                        System.out.println("Esercizi inseriti: " + eserciziOggi.size());
                        Allenamento allenamentoSvolto = new Allenamento(id, dataFormattata, contenitoreMuscoli, eserciziOggi);
                        palestra.add(allenamentoSvolto);
                        System.out.println("Esercizi nell'allenamento: " + allenamentoSvolto.getEserciziSvolti().size());
                    }

                    case 2 -> {
                        stampoArrayList(palestra);
                        tempoLettura();
                    }

                    case 0 -> repeat = false;
                    default -> System.out.println("Invalid input");
                }
            }

            

        }
        catch(FileNotFoundException e){
            System.out.println("Impossibile trovarte il file.");
        }
        catch(IOException e){
            System.out.println("Qualcosa è andato storto.");
        }
    }
    static void menu(){
        System.out.println("1. Inserire allenamento");
        System.out.println("2. Visualizzazione tutti allenamenti");
        System.out.println("3. Ricerca allenamento");
        System.out.println("4. Modifica allenamento");
        System.out.println("5. Eliminazione allenamento");
        System.out.println("0. Esci");
        System.out.print("Inserisci: ");
    }

    static void stampoArrayList(ArrayList<Allenamento> palestra){
        for(int i = 0; i < palestra.size(); i++){
            System.out.println(palestra.get(i));
        }
    }

    static void tempoLettura(){
        try{
            Thread.sleep(5000);
        }
        catch(InterruptedException e){

        }
    }

}