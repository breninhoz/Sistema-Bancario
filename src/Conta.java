import java.util.ArrayList;
import java.util.List;

public abstract class Conta {

    protected Cliente cliente;
    protected double saldo;

    public Conta(Cliente cliente) {
        this.cliente = cliente;
    }

    public void depositar(double valor) {
        saldo += valor;
        registrarTransacao("Depósito", valor);
    }

    public void sacar(double valor) {
        saldo -= valor;
        registrarTransacao("Saque", valor);
    }

    protected void registrarTransacao(String tipo, double valor) {
        transacoes.add(new Transacao(tipo, valor, saldo));
    }

    public void mostrarExtrato() {
        System.out.println("===== EXTRATO =====");

        for (Transacao t : transacoes) {
            System.out.println(
                t.getData() + " | " +
                t.getTipo() + " | R$ " +
                t.getValor() + " | Saldo: R$ " +
                t.getSaldoApos()
            );
        }

        System.out.println("==================");
    }

    private List<Transacao> transacoes = new ArrayList<>();

    public double getSaldo() {
        return saldo;
    }

    public void transferir(double valor, Conta destino) {
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para transferência");
        } else {
            this.sacar(valor);
            destino.depositar(valor);
        }
    }
}
