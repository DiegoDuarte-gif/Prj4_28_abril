// Diego Ferreira Duarte
// RA: 1261933438

import java.util.Scanner;

public class App {

    public static int contarPares(int[] lista) {
        int contador = 0;

        for (int i = 0; i < lista.length; i++) {
            if (lista[i] % 2 == 0) {
                contador++;
            }
        }
        return contador;
    }
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite 5 números inteiros separados somente por espaço: ");
        int[] numeros = new int[5];
        for (int i = 0; i < 5; i++) {
            numeros[i] = scanner.nextInt();
        }
        int totalPares = contarPares(numeros);
        System.out.println("Quantidade de pares: " + totalPares);
        scanner.close();
    }
}