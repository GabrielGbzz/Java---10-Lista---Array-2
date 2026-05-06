package Lista_array2;

import java.util.Scanner;

public class soma_e_media {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int[] vet = new int[10];
        int soma = 0;
        System.out.println("Digite 10 numeros");
        for (int i = 0; i < 10; i++){
            vet[i] = sm.nextInt();
            soma += vet[i];
        }
        System.out.println("A soma dos numeros são: " + soma);
        System.out.println();
        System.out.println("A sua media é: " + soma/10);
        sm.close();
    }
}
