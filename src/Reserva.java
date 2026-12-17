// Rafaelo De Mello Rondon | PB | TP2
import java.time.LocalDate;

final class Reserva {
    final Livro livro;
    final Membro membro;
    private final LocalDate data;
    private String situacao = "aberta";
    Reserva(Livro livro, Membro membro, LocalDate data) {
        this.livro = livro;
        this.membro = membro;
        this.data = data;
    }
    void encerrar(boolean atendida) {
        if (!situacao.equals("aberta")) throw new IllegalStateException("Reserva encerrada.");
        situacao = atendida ? "atendida" : "cancelada";
    }
    public String toString() {
        return membro.matricula + " | " + livro.getTitulo() + " | " + data.format(Main.FORMATO) + " | " + situacao;
    }
}
