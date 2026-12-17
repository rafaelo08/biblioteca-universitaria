// Rafaelo De Mello Rondon | PB | TP2
public abstract class Usuario {
    private String nome;

    protected Usuario(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Informe o nome.");
        }
        this.nome = nome.trim();
    }

    protected void alterarNome(String novo) {
        if (novo == null || novo.isBlank()) throw new IllegalArgumentException("Nome vazio.");
        nome = novo.strip();
    }

    public String getNome() {
        return nome;
    }

    public abstract boolean podeGerenciarAcervo();

    public abstract boolean podeConfirmarEmprestimo();

    public final void exigirPermissao() {
        if (!podeConfirmarEmprestimo()) {
            throw new SecurityException("Somente o bibliotecário pode confirmar a retirada.");
        }
    }
}
