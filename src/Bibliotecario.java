// Rafaelo De Mello Rondon | PB | TP2
public final class Bibliotecario extends Usuario {
    public Bibliotecario(String nome) {
        super(nome);
    }

    @Override
    public boolean podeGerenciarAcervo() {
        return true;
    }

    @Override
    public boolean podeConfirmarEmprestimo() {
        return true;
    }
}
