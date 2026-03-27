import java.time.LocalDateTime;

public class Transacao {

    private String tipo;
    private double valor;
    private LocalDateTime data;
    private double saldoApos;

    public Transacao(String tipo, double valor, double saldoApos) {
        this.tipo = tipo;
        this.valor = valor;
        this.data = LocalDateTime.now();
        this.saldoApos = saldoApos;
    }

    public String getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    public LocalDateTime getData() {
        return data;
    }

    public double getSaldoApos() {
        return saldoApos;
    }
}
