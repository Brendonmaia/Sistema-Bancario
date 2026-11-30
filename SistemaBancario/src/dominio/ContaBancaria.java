package dominio;

public class ContaBancaria {
    private String titular;
    private int numeroConta;
    private double saldo;

    public void setTitular(String titular) {
        if (titular == null || titular.trim().isEmpty()) {
            System.out.println("Erro: o titular não pode ser nulo, vazio ou conter apenas espaços.");
            return;
        }
        this.titular = titular.trim();
    }

    public void setNumeroConta(int numeroConta) {
        if (numeroConta <= 0) {
            System.out.println("Erro: o número da conta deve ser maior que zero.");
            return;
        }
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return this.titular;
    }

    public int getNumeroConta() {
        return this.numeroConta;
    }

    public double getSaldo() {
        return this.saldo;
    }

    private boolean isValorValido(double valor) {
        return !Double.isNaN(valor) && !Double.isInfinite(valor);
    }

    public void depositar(double valor) {
        if (!isValorValido(valor) || valor <= 0) {
            System.out.println("Erro: o valor do depósito deve ser maior que zero e finito.");
            return;
        }
        this.saldo += valor;
    }

    public void sacar(double valor) {
        if (!isValorValido(valor) || valor <= 0) {
            System.out.println("Erro: o valor do saque deve ser maior que zero e finito.");
            return;
        }
        if (valor > this.saldo) {
            System.out.println("Erro: saldo insuficiente para realizar o saque.");
            return;
        }
        this.saldo -= valor;
    }

    public void transferir(ContaBancaria destino, double valor) {
        if (destino == null) {
            System.out.println("Erro: a conta de destino não pode ser nula.");
            return;
        }
        if (destino == this) {
            System.out.println("Erro: não é possível transferir para a mesma conta.");
            return;
        }
        if (!isValorValido(valor) || valor <= 0) {
            System.out.println("Erro: o valor da transferência deve ser positivo e finito.");
            return;
        }
        if (valor > this.saldo) {
            System.out.println("Erro: saldo insuficiente para realizar a transferência.");
            return;
        }
        this.saldo -= valor;
        destino.saldo += valor;
    }

    public void exibirDados() {
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.printf("Saldo: R$ %.2f%n", this.saldo);
    }
}