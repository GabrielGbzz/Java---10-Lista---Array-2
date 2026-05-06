package Lista_array2;

import java.util.Scanner;

public class busca_linear {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
       boolean encon = false;
        int[] vet = {10,43,45,756,34,23,43,38,21,12};
        System.out.println("Digite seu numero");
        for (int i = 0; i < vet.length; i++) {
            int n = sm.nextInt();
            if (n == vet[i]) {
                System.out.println("O numero está presente no vetor");
                System.out.println("O numero está no indice: " + i);
                encon = true;
                break;

            }
        }
             if (!encon){
                System.out.println("Não está presente no vetor");
            }
             sm.close();


    }
}
