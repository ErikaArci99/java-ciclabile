package org.lessons.java;

public class ElencoInteri {
    private int[] elementi; // array degli interi
    private int posizione; // posizione corrente

    // costruttore con array
    public ElencoInteri(int[] elementi) {
        this.elementi = elementi;
        this.posizione = 0;
    }

    // restituisce il prossimo elemento o -1 se finiti
    public int getElementoSuccessivo() {
        if (posizione >= elementi.length) {
            return -1;
        }
        return elementi[posizione++];
    }

    // dice se ci sono ancora elementi
    public boolean hasAncoraElementi() {
        return posizione < elementi.length;
    }
}
