public class ContaPoupanca extends ContaBancaria{
    private double taxaJuros;

    public ContaPoupanca(String titular, String numeroConta, double saldo, double taxaJuros) {
        super(titular, numeroConta, saldo);
        this.setTaxaJuros(taxaJuros);
    }

    public double getTaxaJuros() {
        return taxaJuros;
    }

    public void setTaxaJuros(double taxaJuros) {
        this.taxaJuros = taxaJuros;
    }

    public void renderJuros() {
        double juros = getSaldo() * (taxaJuros / 100);
        depositar(juros);
        System.out.println("Juros de R$" + juros + "aplicados.");
    }
}
