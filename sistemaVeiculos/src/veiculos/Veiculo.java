package veiculos;

public class Veiculo {
    protected String placa;
    protected String marca;
    protected double preco;

    public Veiculo(String placa, String marca, double preco) {
        this.placa = placa;
        this.marca = marca;
        this.preco = preco;

    }

    public void mostrarDados() {
        System.out.printf("Placa %s | Marca: %s | Preco: R$ %2.f%n", placa, marca, preco);

    }
}