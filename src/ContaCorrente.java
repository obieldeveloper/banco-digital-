public class ContaCorrente extends Conta {

    private double limite = 500;

    public ContaCorrente(Cliente cliente) {
        super(cliente);
    }

    @Override
    public void sacar(double valor) {
        if (valor > saldo + limite) {
            System.out.println("Limite insuficiente!");
            return;
        }
        saldo -= valor;
        historico.add("Saque CC: -" + valor);
    }

    @Override
    public void imprimirExtrato() {
        System.out.println("=== Conta Corrente ===");
        imprimirInfosComuns();
    }
}
