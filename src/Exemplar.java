// Rafaelo De Mello Rondon | PB | TP2
public final class Exemplar {
    private final Livro livro;
    private final String patrimonio;
    private Condicao condicao = Condicao.ADEQUADO;

    Exemplar(Livro livro, String patrimonio) {
        this.livro = livro;
        this.patrimonio = patrimonio;
    }

    public Livro getLivro() { return livro; }
    public String getPatrimonio() { return patrimonio; }
    public Condicao getCondicao() { return condicao; }

    public void alterarCondicao(Usuario operador, Condicao nova) {
        if (operador == null || !operador.podeGerenciarAcervo())
            throw new SecurityException("Acesso restrito ao bibliotecário.");
        if (nova == null) throw new IllegalArgumentException("Informe a condição.");
        condicao = nova;
    }
}
