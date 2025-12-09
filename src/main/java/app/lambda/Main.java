package app.lambda;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int x = sc.nextInt();

        System.out.println("Digite outro numero: ");
        int y = sc.nextInt();

        Calculadora resultado = (a, b) -> System.out.println("A soma foi: " + (x + y));

        resultado.somar(x, y);
        sc.close();

    }
}