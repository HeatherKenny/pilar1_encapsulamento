public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria(100.0);
        System.out.println("Saldo inicial: " + conta.getSaldo());

        conta.depositar(50);
        System.out.println("Saldo após depósito de 50: " + conta.getSaldo());

        conta.sacar(30);
        System.out.println("Saldo após saque de 30: " + conta.getSaldo());

        try {
            conta.sacar(1000); // deve lançar SaldoInsuficienteException
        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro ao sacar: " + e.getMessage());
        }

        try {
            conta.depositar(-10); // deve lançar IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao depositar: " + e.getMessage());
        }
    }
}
