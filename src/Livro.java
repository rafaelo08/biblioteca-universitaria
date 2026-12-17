// Rafaelo De Mello Rondon | PB | TP2
import java.util.ArrayList;
import java.util.List;

public final class Livro {
    private String titulo, autor;
    private final String isbn;
    void editar(String titulo, String autor) {
        String novo = validar(titulo);
        this.autor = validar(autor);
        this.titulo = novo;
    }
    void remover(Exemplar e) { exemplares.remove(e); }
    private final List<Exemplar> exemplares = new ArrayList<>();

    public Livro(String titulo, String autor, String isbn) {
        this.titulo = validar(titulo);
        this.autor = validar(autor);
        this.isbn = validar(isbn);
    }

    private static String validar(String texto) {
        if (texto == null || texto.isBlank())
            throw new IllegalArgumentException("Preencha todos os campos.");
        return texto.strip();
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public List<Exemplar> getExemplares() { return List.copyOf(exemplares); }

    public Exemplar adicionarExemplar(Usuario operador, String patrimonio) {
        if (operador == null || !operador.podeGerenciarAcervo())
            throw new SecurityException("Acesso restrito ao bibliotecário.");
        String codigo = validar(patrimonio);
        for (Exemplar copia : exemplares) {
            if (copia.getPatrimonio().equals(codigo))
                throw new IllegalArgumentException("Patrimônio repetido.");
        }
        Exemplar nova = new Exemplar(this, codigo);
        exemplares.add(nova);
        return nova;
    }
}
