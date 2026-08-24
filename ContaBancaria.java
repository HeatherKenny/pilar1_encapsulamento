public class ContaBancaria {
    private double saldo; // Ninguém acessa diretamente fora da classe

    public ContaBancaria() {
        this.saldo = 0.0;
    }

    public ContaBancaria(double saldoInicial) {
        if (saldoInicial < 0) throw new IllegalArgumentException("Saldo inicial não pode ser negativo.");
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("Valor deve ser positivo.");
        this.saldo += valor; // Acesso controlado com validação
    }

    public void sacar(double valor) {
        if (valor <= 0) throw new IllegalArgumentException("Valor deve ser positivo.");
        if (valor > saldo) throw new SaldoInsuficienteException("Saldo insuficiente.");
        this.saldo -= valor;
    }

    public double getSaldo() {
        return saldo; // Só leitura - sem setSaldo() para proteger a integridade
    }
}