package Lista_array2;
import java.util.Scanner;
public class troca_de_elementos {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        int[] vet = new int[12];
        for (int i = 0; i < 12; i++) {
            System.out.println("Posição: " + (i + 1));
            vet[i] = sm.nextInt();
        }
        for (int i = 0; i < 6; i++) {
            int temp = vet[i];
            vet[i] = vet[i + 6];
            vet[i + 6] = temp;

        }
        System.out.print("Vetor Resultante: ");
        for (int num : vet) System.out.print(num + " ");
        sm.close();
    }
}
