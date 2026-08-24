public class ContaBancaria {
    private double saldo; //Ninguém acessa diretamente fora

    public void depositar(double valor){
        if (valor <=0) throw new IllegalArgumentException("Valor deve ser positivo?");
        this.saldo += valor; //Acesso controlado com validação

    }

    public void sacar (double valor){
        if (valor > saldo) throw new SaldoInsuficienteException("Saldo Insuficiente.");
        this.saldo -= valor;
    }

    public double getSaldo(){
        return saldo; // Só leitura - sem setSaldo() para proteger a integridade
    }
}
