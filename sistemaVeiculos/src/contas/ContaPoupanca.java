package contas;

public class ContaPoupanca extends Conta {
    private double taxaRendimentoMensal;

    public ContaPoupanca(String numero, String titular, double saldo, double taxa) {
        super(numero, titular, saldo);
        this.taxaRendimentoMensal = taxa;
    }

    public double getTaxaRendimentoMensal() {
        return taxaRendimentoMensal;
    }

    public void setTaxaRendimentoMensal(double taxa) {
        this.taxaRendimentoMensal = taxa;
    }

    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Taxa de rendimento mensal: " + taxaRendimentoMensal + "%");
    }

    public void mostrarDados(boolean emTaxaAnual) {
        super.mostrarDados();
        if (emTaxaAnual) {
            System.out.println("Taxa anual aproximada: " + (taxaRendimentoMensal * 12) + "%");
        } else {
            System.out.println("Taxa mensal: " + taxaRendimentoMensal + "%");
        }
    }
}
