package Lista_array2;
import java.util.Scanner;
public class contagem_de_ocorrencias {
    public static void main(String[] args) {
        Scanner sm = new Scanner(System.in);
        char[] vet = new char[15];
        int cont = 0;
        for(int i = 0; i < 15; i++){
            System.out.println("Digite seu caracter: " + (i+1));
            vet[i] = sm.next().charAt(0);
            if (vet[i] == 'a' || (vet[i]) == 'e' || vet[i] == 'i' || vet[i] == 'o' || vet[i] == 'u'){
                cont++;
            }

        }
        System.out.println("O numero de vogais são: " + cont);
        sm.close();
    }


}
