public class Nodo {
    private int peso;
    private Nodo destra;
    private Nodo sinistra;

    public Nodo(int peso){
        this.peso = peso;
    }

    public int getPeso(){
        return this.peso;
    }

    public boolean aggiungiDestra(Nodo d){
        if (this.destra != null){
            return false;
        }
        this.destra = d;
        return true;
    }

    public boolean aggiungiSinistra(Nodo s){
        if (this.sinistra != null){
            return false;
        }
        this.sinistra = s;
        return true;
    }

    public int pesoTotale(){
        if (this.sinistra == null && this.destra == null) {
            return this.peso;
        }
        int somma = this.peso;
        if (this.sinistra != null) {
            somma += this.sinistra.pesoTotale();
        }
        if (this.destra != null) {
            somma += this.destra.pesoTotale();
        }
        return somma;
    }



}
