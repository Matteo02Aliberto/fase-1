package org.example;
import java.util.Scanner;

public class Calcolatrice {
   public static void main (String[] args){
       Scanner input = new Scanner(System.in);
       double numero1 , numero2, risultato=0;
       char operatore;
       boolean operazionevalida = true;
        System.out.println("------Calcolatrice------");
       System.out.println("Inserisci il primo numero");
       numero1 = input.nextDouble();
       System.out.println("Inserisci uno di questi operatori: +,-,*,/,");
       operatore= input.next().charAt(0);
       System.out.println("Inserisci il secondo numero");
       numero2 = input.nextDouble();
       if (operatore=='+') {
           risultato= numero1+numero2;
           System.out.println(risultato);
       } else if (operatore== '-') {
           risultato= numero1-numero2;
           System.out.println(risultato);
       } else if (operatore== '*') {
           risultato= numero1*numero2;
           System.out.println(risultato);
       } else if (operatore=='/') {
           if (numero2==0)
           {System.out.println("L'operazione non e' valida");}
           else {risultato=numero1/numero2;
           System.out.println(risultato);}
       } input.close();
   }
}