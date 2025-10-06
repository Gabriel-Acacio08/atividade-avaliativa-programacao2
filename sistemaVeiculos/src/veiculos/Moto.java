package veiculos;

public class Moto extends Veiculo {
    private int cilindradas;
    public Moto(String placa, String marca, double preco, int cilindradas) {
        super(placa, marca, preco);
        this.cilindradas = cilindradas;
    }
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Cilindradas: " + cilindradas);
    }

    public void mostrarDados(Boolean emHP) {
        super.mostrarDados();
        if (emHP) {
            double hp = cilindradas / 15.0;
            System.out.printf("Potência aproximada: %.1f HP%n", hp);
        } else {
            System.out.println("Cilindradas: " + cilindradas);
        }
    }
}
