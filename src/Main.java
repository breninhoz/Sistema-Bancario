public class Main {
    public static void main(String[] args) {

        Cliente cliente1 = new Cliente("Brenner", "103");
        Cliente cliente2 = new Cliente("Maria", "203");

        Conta conta1 = new ContaCorrente(cliente1);
        Conta conta2 = new ContaPoupanca(cliente2);

        conta1.depositar(500);
        conta1.sacar(100);

        conta1.mostrarExtrato();
    }
}
