public class ContaCorrente extends Conta {
    public ContaCorrente(Cliente cliente) {
        super(cliente);
    }

    @Override
    public void sacar(double valor) {
        double taxa = 2.0;

        if (valor + taxa > saldo) {
            System.out.println("Saldo insuficiente");
        } else {
            saldo -= (valor + taxa);
            registrarTransacao("Saque", valor);
        }
    }
}
