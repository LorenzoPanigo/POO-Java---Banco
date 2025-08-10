public class ContaBancaria {
    private String titular;
    private String numeroConta;
    private double saldo;

    public ContaBancaria(String titular, String numeroConta, double saldo) {
        this.setTitular(titular);
        this.setNumeroConta(numeroConta);
        this.setSaldo(saldo);
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar (double valor) {
        setSaldo(getSaldo() + valor);
        System.out.printf("Saldo de %.2f realizado com sucesso!", valor);
    }

    public void sacar (double valor) {
        setSaldo(getSaldo() - valor);
        System.out.printf("Saque de %.2f efetuado com sucesso!", valor);
    }

    public void exibirInformaçoes() {
        System.out.println("Titular: " + getTitular());
        System.out.println("Código da conta: " + getNumeroConta());
        System.out.println("Saldo na conta: " + getSaldo());
    }
}
