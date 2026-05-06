package Lista_array2;

import java.util.Scanner;

public class filtro_de_pares {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int[] vet = new int[20];
        int[] paresTemp = new int[20];
        int cont = 0;
        System.out.println("Escreva 20 números");
        for (int i = 0; i < 20; i++) {
            vet[i] = sm.nextInt();
            if (vet[i] % 2 == 0) {
                paresTemp[cont] = vet[i];
                cont++;
            }
        }
        
        System.out.println("pares.");
            for (int i = 0; i < cont; i++) {
                System.out.print(paresTemp[i] + " ");

            }
            sm.close();

    }
}
