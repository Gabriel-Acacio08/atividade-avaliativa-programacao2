package contas;

public class ContaInvestimento extends Conta {
    private double taxaAdministracao;

    public ContaInvestimento(String numero, String titular, double saldo, double taxaAdmin) {
        super(numero, titular, saldo);
        this.taxaAdministracao = taxaAdmin;
    }

    public double getTaxaAdministracao() { return taxaAdministracao; }
    public void setTaxaAdministracao(double taxaAdmin) {}

    public void mostarDados(boolean considerarTaxa){
        super.mostrarDados();
        if(considerarTaxa){
            double saldoLiquido = getSaldo() - (getSaldo() * taxaAdministracao)/100;
            System.out.printf("Saldo líquido após a taxa: R$ %2.f%n", saldoLiquido);
        }
    }
}
