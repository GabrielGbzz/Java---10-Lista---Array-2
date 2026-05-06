package Lista_array2;

import java.util.Scanner;

public class localizador_de_extremos {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        double[] vet = new double[15];
        double maior = Double.NEGATIVE_INFINITY;
        double menor = Double.POSITIVE_INFINITY;
        int cont = 0;
        int cont2 = 0;
        for (int i = 0; i < 15; i++) {
            System.out.println("Digite o valor da posição: " + i + ": ");
            vet[i] = sm.nextDouble();

            if (vet[i] < menor){
                menor = vet[i];
                cont = i;

            }
            if (vet[i] > maior){
                maior = vet[i];
                cont2 = i;
            }

        }
        System.out.println("O maior número é: " +  maior + " na posição: " + cont2 );
        System.out.println("O menor número é: " + menor + "Na posição: " + cont);
sm.close();
    }
}
