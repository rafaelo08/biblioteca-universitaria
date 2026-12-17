// Rafaelo De Mello Rondon | PB | TP2
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

final class Emprestimo {
    final Membro membro;
    final Exemplar exemplar;
    final LocalDate retirada, prazo;
    private LocalDate devolucao;

    Emprestimo(Membro membro, Exemplar exemplar, LocalDate retirada) {
        this.membro = membro;
        this.exemplar = exemplar;
        this.retirada = retirada;
        prazo = retirada.plusDays(14);
    }

    boolean ativo() { return devolucao == null; }

    long devolver(LocalDate dia) {
        if (!ativo() || dia.isBefore(retirada))
            throw new IllegalArgumentException("Devolução inválida.");
        devolucao = dia;
        return Math.max(0, ChronoUnit.DAYS.between(prazo, dia));
    }

    public String toString() {
        return membro.matricula + " | " + exemplar.getPatrimonio() + " | retirada " + retirada.format(Main.FORMATO)
            + " | prazo " + prazo.format(Main.FORMATO) + (ativo() ? " | aberto" : " | devolvido " + devolucao.format(Main.FORMATO));
    }
}
