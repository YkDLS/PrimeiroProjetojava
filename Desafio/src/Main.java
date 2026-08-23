import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int escolha = 0;
        double saldoAtual = 2000;
        double valorRecebe = 0;
        double valorTransfere = 0;
        String nome = "Diogo Lins dos Santos";
        String tipoConta = "Corrente";


        System.out.println("\n Dados Iniciais do Cliente: \n");

        System.out.println("Nome:                    " + nome);
        System.out.println("Tipo de conta:           " + tipoConta);
        System.out.println("Saldo Inicial:" + "           R$" + saldoAtual);

        System.out.println("\n---------------------------------\n");

        System.out.println("Operações\n");


        while (escolha != 4) {


            System.out.println("1- Consultar Saldos");
            System.out.println("2- Receber Valor");
            System.out.println("3- Transferir Valor");
            System.out.println("4- Sair");

            System.out.print("\nDigite a opção desejada:");
            try{

                escolha = scanner.nextInt();

                switch (escolha) {
                    case 1:
                        System.out.println("Seu saldo atual é R$ " + saldoAtual);
                        break;

                    case 2:
                        System.out.print("Digite o valor a ser Recebido R$");
                        valorRecebe = scanner.nextDouble();

                        while (valorRecebe <= 0) {
                            System.out.println("Valor a receber é inválido! Tente novamente \n");
                            valorRecebe = scanner.nextDouble();
                        }

                        saldoAtual += valorRecebe;
                        break;
                    case 3:
                        System.out.print("Digite o valor a ser Transferido R$");
                        valorTransfere = scanner.nextDouble();

                        while (valorTransfere > saldoAtual || valorTransfere < 0) {
                            System.out.println("Valor de transferencia é maior que o saldo atual! Tente novamente \n");
                            valorTransfere = scanner.nextDouble();
                        }

                        saldoAtual -= valorTransfere;
                        break;
                    case 4:
                        System.out.println("\n Nenhuma ação realizada, até logo!!");
                        break;
                    default:
                        System.out.println(" \nInválido! Digite novamente \n");
                }
            }catch (InputMismatchException e) {
                System.out.println(" \n Erro: Você precisa digitar um número inteiro válido. \n");
                scanner.next();
            }
        }
    }
}