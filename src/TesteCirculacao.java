// Rafaelo De Mello Rondon | PB | TP2
import java.time.LocalDate;
import java.math.BigDecimal;

public class TesteCirculacao {
    static void recusar(Runnable tentativa) {
        try { tentativa.run(); }
        catch (IllegalArgumentException | IllegalStateException | SecurityException esperado) { return; }
        throw new AssertionError("Operação indevida aceita");
    }
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        Usuario u = new Bibliotecario("Lucas");
        Membro a = new Membro("Ana", "A", Membro.Tipo.ALUNO);
        Membro p = new Membro("Paulo", "P", Membro.Tipo.PROFESSOR);
        LocalDate d = LocalDate.of(2026, 12, 1);
        b.cadastrar(u, a);
        b.cadastrar(u, p);
        b.cadastrar(u, new Livro("Teste", "Autor", "L"));
        for (int i=1; i<=4; i++) b.adicionar(u, "L", ""+i);
        recusar(() -> b.reservar(p, "L", d));
        recusar(() -> b.emprestar(p, "P", "1", d));
        for (int i=1; i<=3; i++) b.emprestar(u, "A", ""+i, d);
        b.reservar(p, "L", d);
        recusar(() -> b.emprestar(u, "A", "4", d));
        recusar(() -> b.emprestar(u, "P", "1", d));
        recusar(() -> b.devolver(u, "1", d.minusDays(1), Condicao.ADEQUADO));
        if (b.devolver(u, "1", d.plusDays(14), Condicao.DANIFICADO) != null) throw new AssertionError();
        recusar(() -> b.emprestar(u, "P", "1", d.plusDays(14)));
        b.emprestar(u, "A", "4", d.plusDays(14));
        Multa m = b.devolver(u, "2", d.plusDays(17), Condicao.ADEQUADO);
        if (m.valor.compareTo(new BigDecimal("3.00")) != 0) throw new AssertionError();
        recusar(() -> b.devolver(u, "2", d.plusDays(18), Condicao.ADEQUADO));
        b.pagar(u, 1);
        recusar(() -> b.pagar(u, 1));
        b.encerrar(u, 1, false);
        b.remover(u, "M", "P");
        recusar(() -> b.reservar(p, "L", d.plusDays(18)));
        System.out.println("Circulação validada.");
    }
}
