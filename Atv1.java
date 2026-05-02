package ListaDesafiolivre;

import java.util.Scanner;

public class Atv1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int divisao;
        int multiplicacao;
        int soma;
        int cont = 0;
        System.out.println("Digite um numero, se o numero for par ele e dividido por 2");
        System.out.println("Se o numero for impar ele e multiplicado pro 3 e soma mais 1");
        do {
            n = sc.nextInt();
            if (n % 2 == 0) {
                divisao = n / 2;
                cont++;
                System.out.println("A divisão do numero par é:" + divisao);
            } else {
                multiplicacao = n * 3 + 1;
                cont++;
                System.out.println("A multiplicação do seu numero mais a soma dele é: " + multiplicacao);
            }
        } while (n != 1);
        System.out.println("A quantidade de processos matematicos usados foram: " +cont);
sc.close();
    }

}

