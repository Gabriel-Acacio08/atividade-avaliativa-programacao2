package contas;

import java.util.ArrayList;
import java.util.Scanner;

public class MainBanco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Conta> contas = new ArrayList<>();

        int opcao;
        do {
            System.out.println("\n=== Cadastro de Contas ===");
            System.out.println("1 - contas.Conta Corrente");
            System.out.println("2 - contas.Conta Poupança");
            System.out.println("3 - contas.Conta Investimento");
            System.out.println("0 - Encerrar");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.print("Número da conta: ");
                String numero = sc.nextLine();
                System.out.print("Titular: ");
                String titular = sc.nextLine();
                System.out.print("Saldo inicial: ");
                double saldo = sc.nextDouble();
                System.out.print("Limite cheque especial: ");
                double limite = sc.nextDouble();
                contas.add(new ContaCorrente(numero, titular, saldo, limite));
            } else if (opcao == 2) {
                System.out.print("Número da conta: ");
                String numero = sc.nextLine();
                System.out.print("Titular: ");
                String titular = sc.nextLine();
                System.out.print("Saldo inicial: ");
                double saldo = sc.nextDouble();
                System.out.print("Taxa rendimento mensal (%): ");
                double taxa = sc.nextDouble();
                contas.add(new ContaPoupanca(numero, titular, saldo, taxa));
            } else if (opcao == 3) {
                System.out.print("Número da conta: ");
                String numero = sc.nextLine();
                System.out.print("Titular: ");
                String titular = sc.nextLine();
                System.out.print("Saldo inicial: ");
                double saldo = sc.nextDouble();
                System.out.print("Taxa administração (%): ");
                double taxa = sc.nextDouble();
                contas.add(new ContaInvestimento(numero, titular, saldo, taxa));
            }

        } while (opcao != 0);

        System.out.println("\n=== Contas Cadastradas ===");
        for (Conta c : contas) {
            c.mostrarDados();
            System.out.println("-----------------------");
        }

        System.out.println("Sistema encerrado.");
        sc.close();
    }
}