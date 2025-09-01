import java.util.Scanner;
public class guardaroupa {
    public static double dolar=4.20;
    public static double euro=6.47;
    public static double libras=7.37;
    public static void main(String[]args){
        Scanner leitor=new Scanner(System.in);
        System.out.println("De digite o valor em euro pra real:");
        double valoreuro=leitor.nextDouble();
        System.out.println("Digite o valor de libras pra real:");
        double valorlibra=leitor.nextDouble();
        System.out.println("Digite o valor em dolares para reais: ");
        double valor=leitor.nextDouble();
        double cotacao =dolar*valor;
        double valoreurototal=valoreuro*euro;
        double valorlibrastotal=valorlibra*libras;
        System.out.printf("O valor de dolar para  reais é: %2f, o valor de euro pra real: %2f, o valor de libras para real: %2f ",cotacao,valoreurototal,valorlibrastotal);
        leitor.close();
    }
}
