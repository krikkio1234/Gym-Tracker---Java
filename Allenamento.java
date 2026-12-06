import java.time.LocalDate;
import java.util.ArrayList;

public class Allenamento {
    static int cont = 0;
    private int id;
    private LocalDate data;
    private ArrayList<String> gruppiMuscolari;
    private ArrayList<Esercizio> eserciziSvolti;

    public Allenamento(int id, LocalDate data, ArrayList<String> gruppiMuscolari, ArrayList<Esercizio> eserciziSvolti){
        this.data = data;
        this.gruppiMuscolari = gruppiMuscolari;
        this.eserciziSvolti = eserciziSvolti;
        this.id = cont;
        cont++;
    }

    public int getId(){
        return this.id;
    }   

    public LocalDate getData(){
        return this.data;
    }

    public ArrayList<String> getGruppiMuscolari(){
        return this.gruppiMuscolari;
    }

    public ArrayList<Esercizio> getEserciziSvolti(){
        return this.eserciziSvolti;
    }

    public static void setContatore(int contatore){
        Allenamento.cont = contatore;
    }

    @Override 
    public String toString(){
        String frase = "Allenamento" + id + "#\n"  + data + 
        "\nMuscoli allenati: " + String.join(",", gruppiMuscolari); 

        for(int i = 0; i < eserciziSvolti.size(); i++){
            frase += "\n" + eserciziSvolti.get(i);
        }

        return frase + "\n-";
    }
}
