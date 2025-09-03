package org.lessons.java;

public class Main {
    public static void main(String[] args) {
        int[] numeri = { 10, 20, 30 };
        ElencoInteri elenco = new ElencoInteri(numeri);

        while (elenco.hasAncoraElementi()) {
            System.out.println(elenco.getElementoSuccessivo());
        }
        // Provo a leggere un numero in più
        System.out.println(elenco.getElementoSuccessivo()); // stampa -1
    }
}
