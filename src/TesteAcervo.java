// Rafaelo De Mello Rondon | PB | TP2
public class TesteAcervo {
    public static void main(String[] args) {
        Usuario admin = new Bibliotecario("Lucas");
        Usuario membro = new Membro("Ana", "A1", Membro.Tipo.ALUNO);
        Livro livro = new Livro("Livro de teste", "Autor de teste", "9780000000002");
        for (int i = 1; i <= 5; i++) livro.adicionarExemplar(admin, "00" + i);
        Exemplar terceira = livro.getExemplares().get(2);
        terceira.alterarCondicao(admin, Condicao.DANIFICADO);
        try {
            terceira.alterarCondicao(membro, Condicao.ADEQUADO);
            throw new AssertionError();
        } catch (SecurityException esperado) { System.out.println("Alteração bloqueada."); }
        try {
            livro.adicionarExemplar(admin, "003");
            throw new AssertionError();
        } catch (IllegalArgumentException esperado) { System.out.println(esperado.getMessage()); }
        try {
            livro.getExemplares().clear();
            throw new AssertionError();
        } catch (UnsupportedOperationException esperado) { System.out.println("Lista protegida."); }
        if (livro.getExemplares().size() != 5) throw new AssertionError();
        for (Exemplar e : livro.getExemplares()) {
            Condicao esperada = e.getPatrimonio().equals("003") ? Condicao.DANIFICADO : Condicao.ADEQUADO;
            if (e.getLivro() != livro || e.getCondicao() != esperada) throw new AssertionError();
            System.out.println(e.getPatrimonio() + " " + e.getCondicao());
        }
    }
}
