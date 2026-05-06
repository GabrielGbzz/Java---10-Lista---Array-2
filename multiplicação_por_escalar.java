package Lista_array2;

import java.util.Scanner;

public class multiplicação_por_escalar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] A = new int[10];
        int[] B = new int[10];

        System.out.println("Digite 10 números inteiros");
        for (int i = 0; i < 10; i++) {
            A[i] = sc.nextInt();
        }
        System.out.println("Digite o valor que você deseja realizar a multiplicação");
        int x = sc.nextInt();
        for (int i =0; i<10; i++){
            B[i] = A[i]*x;
        }
        System.out.println("Vetor  á multiplicação do vetor b é:");
        for (int i=0; i<10; i++){
            System.out.println(B[i]);
        }
        sc.close();
    }
}

