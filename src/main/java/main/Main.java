package main;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int contador = 0;
        
        for (int i = 0; i < 5; i++) {
            n = sc.nextInt();
            if (n % 2 == 0) {
                contador++;
            }
        }
        System.out.println(contador + " valores pares");
    }
}
