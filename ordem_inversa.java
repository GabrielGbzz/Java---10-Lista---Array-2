package Lista_array2;

import java.util.Scanner;

public class ordem_inversa {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        String[] vet = new String[10];
        for (int i =0; i < 10; i++){
            System.out.println("Nome do aluno: " + (i+1) + ": ");
            vet[i] = sm.nextLine();
        }
        System.out.println("Lista ordem inversa");
        for (int i = 9; i>= 0; i--){
            System.out.println(vet[i]);
        }
        sm.close();

    }
}
