// Rafaelo De Mello Rondon | PB | TP2
public final class Membro extends Usuario {
    enum Tipo { ALUNO, PROFESSOR, FUNCIONARIO }
    final String matricula;
    private Tipo tipo;
    private boolean ativo = true;
    public Membro(String nome, String matricula, Tipo tipo) {
        super(nome);
        if (matricula.isBlank()) throw new IllegalArgumentException("Matrícula vazia.");
        this.matricula = matricula;
        this.tipo = tipo;
    }
    void desativar() { ativo = false; }
    boolean ativo() { return ativo; }
    void editar(String nome, Tipo tipo, boolean ativo) {
        alterarNome(nome);
        this.tipo = tipo;
        this.ativo = ativo;
    }
    public String toString() { return matricula + " " + getNome() + " " + tipo + (ativo ? " ativo" : " inativo"); }

    @Override
    public boolean podeGerenciarAcervo() {
        return false;
    }

    @Override
    public boolean podeConfirmarEmprestimo() {
        return false;
    }
}
