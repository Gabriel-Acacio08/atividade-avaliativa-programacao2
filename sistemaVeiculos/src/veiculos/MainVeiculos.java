package veiculos;

import java.util.ArrayList;
import java.util.Scanner;

public class MainVeiculos {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        ArrayList<Veiculo> veiculos = new ArrayList<>();

        int opcao;
        opcao = sc.nextInt();
        sc.nextLine();

        do {
            System.out.println("\n === Cadastro Veículos ===");
            System.out.println("1 - veiculos.Carro");
            System.out.println("2 - veiculos.Moto");
            System.out.println("3 - Caminhão");
            System.out.println("0 - Encerrar");
            System.out.println("Escolha: ");
            sc.nextLine();

            if (opcao == 1) {
                System.out.println("Placa: ");
                String placa = sc.nextLine();
                System.out.println("Marca: ");
                String marca = sc.nextLine();
                System.out.println("preco ");
                double preco = sc.nextDouble();
                System.out.println("Número de portas: ");
                int portas = sc.nextInt();
                veiculos.add(new Carro(placa, marca, preco, portas));
            } else if (opcao == 2) {
                System.out.println("Placa: ");
                String placa = sc.nextLine();
                System.out.println("Marca: ");
                String marca = sc.nextLine();
                System.out.println("preco: ");
                double preco = sc.nextDouble();
                System.out.println("Cilindradas: ");
                int cc = sc.nextInt();
                veiculos.add(new Moto(placa, marca, preco, cc));
            } else if (opcao == 3) {
                System.out.println("Placa: ");
                String placa = sc.nextLine();
                System.out.println("Marca: ");
                String marca = sc.nextLine();
                System.out.println("preco: ");
                double preco = sc.nextDouble();
                System.out.println("Capacidade de carga (toneladas): ");
                double carga = sc.nextDouble();
                veiculos.add(new Caminhao(placa, marca, preco, carga));
            }

        } while (opcao != 0);

        System.out.println("\n=== Veículos Cadastrados ===");
        for (Veiculo veiculo : veiculos) {
            veiculo.mostrarDados();
            System.out.println("------------------");
        }
        sc.close();
    }
}
