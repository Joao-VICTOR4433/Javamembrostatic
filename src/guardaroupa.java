import java.util.Scanner;
public class guardaroupa {
    public static double dolar=4.20;
    public static void main(String[]args){
        System.out.println("Digite o valor em dolares para reais: ");
        Scanner leitor=new Scanner(System.in);
        double valor=leitor.nextDouble();
        double cotacao =dolar*valor;
        System.out.printf("O valor em reais é: %2f",cotacao);
        leitor.close();
    }
}
