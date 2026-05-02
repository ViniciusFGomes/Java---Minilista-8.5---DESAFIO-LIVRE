package atividades.listaExtra;

import java.util.Scanner;

public class atv5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double cidadeA = 50000, cidadeB = 150000;

        System.out.println("Digite uma taxa de crescimento anual");
        double taxa = sc.nextInt();

        for (int ano=0;cidadeA < cidadeB;ano++){
            cidadeB = cidadeB + (cidadeB * (1.5 / 100));
            cidadeA = cidadeA + (cidadeA * (taxa / 100));
            double diferenca = cidadeB - cidadeA;

            if ((diferenca <= 10000) ||(ano%5==0)){
                System.out.println("Atenção: Cidades se aproximando em tamanho!");
                if (cidadeB > cidadeA) {
                    System.out.println("A cidade A tem " + (int) cidadeA + " de população e a cidade B tem  " + (int) cidadeB +
                            " de população, resultando em uma diferença de " + (int) diferenca);
                }else {
                    System.out.println("Cidade A ultrapassou com " +(int)cidadeA+ " habitantes");
                }

            }
        }
    }
}