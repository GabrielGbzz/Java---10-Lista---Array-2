package Lista_array2;

import java.util.Scanner;

public class vetor_de_acumulado {
    public static void main(String[] args) {
        int acum = 0;
        Scanner sm = new Scanner(System.in);
        int[] vet = new int[10];
        int[] s = new int[10];
        for (int i = 0; i < 10; i++){
            System.out.println("Digite o seu número: " + (i+1));
            vet[i] = sm.nextInt();
            acum += vet[i];
            s[i] = acum;
        }
        System.out.print("Vetor S (Acumulado): ");
        for (int num : s) System.out.print(num + " ");
    }
}
