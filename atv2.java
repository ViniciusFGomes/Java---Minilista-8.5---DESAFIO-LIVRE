package atividades.listaExtra;

public class atv2 {
    public static void main(String[] args) {
        int n=0,n2=1,soma,soma2;
        soma2=0;
        for (int cont=1;soma2<50000;cont++){
            soma = n + n2;
            if ((soma%2!=0)&&(soma%3==0)){
                soma2=soma2+soma;
            }
            System.out.println(n+"+"+n2+"="+soma);
            n=n2;
            n2=soma;
        }
        System.out.println(soma2);
    }
}
