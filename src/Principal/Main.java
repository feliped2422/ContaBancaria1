package Principal;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Cadastro da conta Nubank:");
        System.out.print("Digite o número da conta: ");
        String numeroNubank = scanner.nextLine();
        System.out.print("Digite o nome do titular: ");
        String titularNubank = scanner.nextLine();
        ContaBancaria contaNubank = new ContaBancaria(numeroNubank, titularNubank);

        System.out.println("\nCadastro da conta Santander:");
        System.out.print("Digite o número da conta: ");
        String numeroSantander = scanner.nextLine();
        System.out.print("Digite o nome do titular: ");
        String titularSantander = scanner.nextLine();
        ContaBancaria contaSantander = new ContaBancaria(numeroSantander, titularSantander);

        int bancoEscolhido;
        do {
            System.out.println("\nEscolha o banco para realizar operações:");
            System.out.println("1 - Nubank");
            System.out.println("2 - Santander");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            bancoEscolhido = scanner.nextInt();

            ContaBancaria contaSelecionada = null;

            if (bancoEscolhido == 1) {
                contaSelecionada = contaNubank;
                System.out.println("\nOperando na conta Nubank...");
            } else if (bancoEscolhido == 2) {
                contaSelecionada = contaSantander;
                System.out.println("\nOperando na conta Santander...");
            } else if (bancoEscolhido == 0) {
                System.out.println("Encerrando o programa...");
                break;
            } else {
                System.out.println("Banco inválido.");
                continue;
            }

            int opcao;
            do {
                System.out.println("\nEscolha uma operação:");
                System.out.println("1 - Depositar");
                System.out.println("2 - Sacar");
                System.out.println("3 - Consultar saldo");
                System.out.println("0 - Voltar ao menu de bancos");
                System.out.print("Opção: ");
                opcao = scanner.nextInt();

                switch (opcao) {
                    case 1:
                        System.out.print("Digite o valor para depósito: R$");
                        double valorDeposito = scanner.nextDouble();
                        contaSelecionada.depositar(valorDeposito);
                        break;
                    case 2:
                        System.out.print("Digite o valor para saque: R$");
                        double valorSaque = scanner.nextDouble();
                        contaSelecionada.sacar(valorSaque);
                        break;
                    case 3:
                        contaSelecionada.consultarSaldo();
                        break;
                    case 0:
                        System.out.println("Voltando ao menu de bancos...");
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } while (opcao != 0);

        } while (bancoEscolhido != 0);

        scanner.close();
    }
}
