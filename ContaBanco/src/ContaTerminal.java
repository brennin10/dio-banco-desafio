import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        //Atributos necessarios
        int numero;
        String agencia;
        String nomeCliente;
        double saldo;
        //coloquei esse scanner, para poder usar tanto "," como "." durante o saldo
        Scanner ler = new Scanner(System.in).useLocale(Locale.US);

        //Perguntas feitas aos usuarios
        System.out.print("Digite o número da Agência: ");
        agencia = ler.nextLine();

        System.out.print("Informe seu número: ");
        numero = ler.nextInt();

        ler.nextLine();
        
        System.out.print("Informe seu nome Completo: ");
        nomeCliente = ler.nextLine();

        System.out.print("Informe seu Saldo atual: ");
        saldo = ler.nextDouble();

        //Mensagem final que aparece na tela 
        System.out.println("Olá " + nomeCliente + ", ficamos muito felizes por ter uma conta em nosso Banco!");
        System.out.println("Sua agência é " + agencia + " e Conta " + numero + ".");
        System.out.println("Seu saldo atual é de R$" + saldo + ".");

        ler.close();
    }
}
