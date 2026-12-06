public class Esercizio {
    private String nome;
    private int serie;
    private int ripetizioni;

    public Esercizio(String nome, int serie, int ripetizioni){
        this.nome = nome;
        this.serie = serie;
        this.ripetizioni = ripetizioni;
    }

    public String getNome(){
        return this.nome;
    }

    public int getSerie(){
        return this.serie;
    }

    public int getRipetizioni(){
        return this.ripetizioni;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setSerie(int serie){
        this.serie = serie;
    }

    public void setRipetizioni(int ripetizioni){
        this.ripetizioni = ripetizioni;
    }

    @Override 
    public String toString(){
        return  nome + ":" + serie + "x" + ripetizioni;
    }

}