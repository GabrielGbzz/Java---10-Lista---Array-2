package Lista_array2;

import java.util.Scanner;

public class verificador_de_gabarito {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        boolean resp = false;
        int cont = 0;
        String[] vet = new String[10];
        String[] vet2 = new String[10];
        for (int i = 0; i < 10; i++) {
            System.out.println("Digite as RESPOSTAS DO GABARITO: " + (i+1));
            vet[i] = sm.next();
        }

            for (int j = 0; j < 10; j++) {
                System.out.println("Digite as RESPOSTAS DO ALUNO: " + (j+1));
                vet2[j] = sm.next();


                int i = 0;
                if (vet[i].equalsIgnoreCase(vet2[j])) {

                    cont++;


                }
            }

                System.out.println("a quantidade de acertos do aluno foi: " + cont);


sm.close();

        }
    }


