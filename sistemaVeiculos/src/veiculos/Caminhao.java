package veiculos;

public class Caminhao extends Veiculo {
    private double capacidadeCarga;

    public Caminhao(String placa, String marca, double preco, double capacidadeCarga) {
        super(placa, marca, preco);
        this.capacidadeCarga = capacidadeCarga;
    }

    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Capacidade de carga: " + capacidadeCarga + "tonelada(s)");
        }

        public void mostrarDados(boolean emKg) {
        super.mostrarDados();
        if (emKg) {
            System.out.println("Capacidade de carga: " + capacidadeCarga * 1000 + "kg");
        } else {
            System.out.println("Capacidade de carga: " + capacidadeCarga + "toneladas");
        }
    }
}
