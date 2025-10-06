package contas;

public class Conta {
private String numero;
private String titular;
private double saldo;

public Conta(String numero, String titular, double saldo) {
    this.numero = numero;
    this.titular = titular;
    this.saldo = saldo;
}

public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public void mostrarDados() {
        System.out.printf("contas.Conta: %s | Titular: %s | Saldo: R$ %.2f%n", numero, titular, saldo);
}

public void mostrarDados(double projecaoPercentual) {
    double saldoProjetado = saldo + (saldo * projecaoPercentual / 100);
    System.out.println("contas.Conta: %s | Titular %s | Saldo atual: R$ %.2f | Saldo projetado: R$ %.2f%n"), numero, titular, saldo, saldoProjetado);
    }
}
