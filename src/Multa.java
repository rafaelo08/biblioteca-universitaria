// Rafaelo De Mello Rondon | PB | TP2
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

final class Multa {
    final Emprestimo emprestimo;
    final BigDecimal valor;
    private boolean paga;
    Multa(Emprestimo e, long dias, BigDecimal diaria) {
        emprestimo = e;
        valor = diaria.multiply(BigDecimal.valueOf(dias));
    }
    void pagar() {
        if (paga) throw new IllegalStateException("Multa já paga.");
        paga = true;
    }
    public String toString() {
        return emprestimo.membro.matricula + " | " + emprestimo.exemplar.getPatrimonio()
            + " | " + NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR")).format(valor)
            + (paga ? " | paga" : " | pendente");
    }
}
