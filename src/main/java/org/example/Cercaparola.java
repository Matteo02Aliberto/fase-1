package org.example;

public class Cercaparola {
    public static void main(String[] args) {
        String frase = "ciao ciao ciao mano";
        String p = "ciao";
        int conteggio = 0;
        int posizione = 0;
        while ((posizione = frase.indexOf(p, posizione)) != -1) {
            conteggio++;
            posizione += p.length();
        }
        System.out.println("La parola " + p + " compare " + conteggio + " volte.");
    }
}

