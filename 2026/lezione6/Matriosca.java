public class Matriosca {
    

    private float volume;
    private String nome;
    private Matriosca contiene;

    /**Matriosca(float v, String n) costruttore che crea una matriosca vuota di volume v e di nome n.
    *Il costruttore lancia un'eccezione di tipo IllegalArgumentException se n}
    *è null o v è negativo o 0.
    */
    public Matriosca(float v, String n){
        if (n == null || v <= 0){
            throw new IllegalArgumentException("Errore");
        }
        this.nome = n;
        this.volume = v;
        this.contiene = null;
    }

    /**boolean inserisci(Matriosca s) inserisce la matriosca s alla matriosca in oggetto.
    *Se la matriosca da aggiungere la stessa matriosca in oggetto o se è null viene prodotto false.
    *Se la matriosca in oggetto già contiene una matriosca o se il volume
    *della matriosca da inserire è maggiore o uguale alla matriosca in oggetto
    *viene prodotto false altrimenti la matriosca è aggiunta e viene prodotto true.
    */
    public boolean inserisci(Matriosca s){
        if (s == this || s == null){
            return false;
        }
        if (this.contiene != null || s.getVolume() >= this.volume ){
            return false;
        }
        this.contiene = s;
        return true;
    }

    /**
     * float getVolume() produce il volume della matriosca.
    */
    public float getVolume(){
        return this.volume;
    }

    public String getNome(){
        return this.nome;
    }

    /**
     * Sovrascrivere il metodo  String toString()
     * di modo che venga prodotta la stringa col nome della matriosca in oggetto e di tutte
     * le matriosche eventualmente contenute.
     * Ad esempio se la matriosca "A" contiene la matrtiosca "B" che contiene la matriosca "C",
     * viene applicato il metodo toStringa alla prima matriosca prodotto "A B C".
     * @see java.lang.Object#toString()
     */
    @Override 
    public String toString(){
        if (this.contiene == null) {
            return this.nome;
        }
        return this.nome + " " + this.contiene.toString();
    }

    /**
     * float volumeTotale() produce la somma dei volumi della matriosca in oggetto e di tutte le matriosche
     * contenute.
     */
    public float volumeTotale(){
        if (this.contiene == null) {
            return this.volume;
        }
        return this.volume + this.contiene.volumeTotale();
    }

    public float volumeTotale2(){
        Matriosca m = this;
        int s = 0;
        while (m.contiene != null) {
            s += m.getVolume();
            m = m.contiene;
        }
        return s + m.volume;
        
    }

}
