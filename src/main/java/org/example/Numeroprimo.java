package org.example;
import java.util.Scanner;

public class Numeroprimo {
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Inserisci un numero");
        int numero = input.nextInt();

        if (isPrimo(numero)) {
            System.out.println("Il numero e' primo.");
        } else {
            System.out.println("Il numero non e' primo");
        }
        input.close();
    }
    public static boolean isPrimo(int n) {
        if (n<=1) {
            return false;
    }  else if (n==2) {
            return true;
        } else if (n%2==0) {
            return true;}
        for (int i=3; i*i<=n; i+=2)
            if (n%i==0) {
                return false;
            } else { return true;}
        return false;
    }
}
