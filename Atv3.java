import java.util.Scanner;
    public class Atv3 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            double n1, n2, n3;
            double media = 0;
            double menor = 0;
            double maior = 0;
            double meio = 0;

            while (true) {
                System.out.println("Escreva qual foi a sua primeira nota ");
                n1 = sc.nextInt();
                if (n1 < 0) {
                    break;
                }
                System.out.println("Escreva sua segunda nota");
                n2 = sc.nextInt();
                System.out.println("Escreva a sua terceira nota");
                n3 = sc.nextInt();
                if (n1 >= n2 && n1 >= n3) {
                    maior = n1;
                    if (n2 >= n3) {
                        meio = n2;
                        menor = n3;
                    } else {
                        meio = n3;
                        menor = n2;
                    }
                } else if (n2 >= n1 && n2 >= n3) {
                    maior = n2;
                    if (n1 >= n3) {
                        meio = n1;
                        menor = n3;
                    } else {
                        meio = n3;
                        menor = n1;
                    }
                } else {
                    maior = n3;
                    if (n1 >= n2) {
                        meio = n1;
                        menor = n2;
                    } else {
                        meio = n2;
                        menor = n1;
                    }
                }
                media = (maior * 5 + meio * 3 + menor * 2) / (5 + 3 + 2);
                System.out.println("A sua media e: " + media);
                if (media >= 7 || menor > 4) {
                    System.out.println("Aprovado Especial");
                } else {
                    System.out.println("Não se qualificou");
                }
            }
            sc.close();
        }
    }



