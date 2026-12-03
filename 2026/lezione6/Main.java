public class Main {

    int numero;

    /**
     * Si vuole modellare un sistema di gestione di Matriosche.
     * Le matriosche sono bambole cave che possono contenere matriosche più piccole.
     * Definire la classe Matriosca caratterizzata
     * da un volume espresso con un attributo di tipo float e contiene di tipo Matriosca.
     * Definire i seguenti metodi:
     *
     *float volumeTotale() produce la somma dei volumi della matriosca in oggetto e di tutte le matriosche
     *contenute.
     *
     * ATTENZIONE é vietato l'uso di classi della libreria standard di Java ad eccezione di
     * String e delle sottoclassi di Exception. Se utile, è possibile definire metodi ausiliari
     * privati in aggiunta a quelli richiesti.
     * */
    public static void main(String[] args) {

        Matriosca m0 = new Matriosca(10, "M0");
        Matriosca m1 = new Matriosca(8, "M1");
        Matriosca m2 = new Matriosca(6, "M2");

        m1.inserisci(m2);
        m0.inserisci(m1);

        System.out.println("M0: " + m0);
        System.out.println("M0 - volume totale: " + m0.volumeTotale());
        System.out.println("M0 - volume totale vs2: " + m0.volumeTotale2());


        Nodo n0 = new Nodo(7);
        Nodo n1 = new Nodo(4);
        Nodo n2 = new Nodo(2);
        Nodo n3 = new Nodo(-4);
        Nodo n4 = new Nodo(5);
        Nodo n5 = new Nodo(6);

        n0.aggiungiSinistra(n1);
        n0.aggiungiDestra(n2);
        n1.aggiungiSinistra(n3);
        n1.aggiungiDestra(n4);
        n2.aggiungiDestra(n5);
        System.out.println("Peso totale N0: " + n0.pesoTotale());

    }


}
