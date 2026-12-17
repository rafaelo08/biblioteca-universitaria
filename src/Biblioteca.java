// Rafaelo De Mello Rondon | PB | TP2
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

final class Biblioteca {
    private final Map<String, Livro> livros = new LinkedHashMap<>();
    private final Map<String, Membro> membros = new LinkedHashMap<>();
    private final Map<String, Exemplar> copias = new LinkedHashMap<>();
    private final List<Emprestimo> historico = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();
    private final List<Multa> multas = new ArrayList<>();
    private final BigDecimal diaria = new BigDecimal("1.00");

    private static void exigir(boolean ok, String mensagem) {
        if (!ok) throw new IllegalArgumentException(mensagem);
    }

    private void administrador(Usuario u) {
        if (!(u instanceof Bibliotecario)) throw new SecurityException("Operação administrativa.");
    }

    private <T> T buscar(Map<String,T> mapa, String chave) {
        exigir(mapa.containsKey(chave), "Registro inexistente: " + chave);
        return mapa.get(chave);
    }

    Membro membro(String id) { return buscar(membros, id); }

    void cadastrar(Usuario u, Membro m) {
        administrador(u);
        exigir(membros.putIfAbsent(m.matricula, m) == null, "Matrícula repetida.");
    }

    void cadastrar(Usuario u, Livro l) {
        administrador(u);
        exigir(l.getExemplares().isEmpty(), "Cadastre as cópias separadamente.");
        exigir(livros.putIfAbsent(l.getIsbn(), l) == null, "ISBN repetido.");
    }

    void adicionar(Usuario u, String isbn, String codigo) {
        administrador(u);
        codigo = codigo.strip();
        exigir(!copias.containsKey(codigo), "Patrimônio repetido.");
        copias.put(codigo, buscar(livros, isbn).adicionarExemplar(u, codigo));
    }

    void editar(Usuario u, String isbn, String titulo, String autor) {
        administrador(u);
        buscar(livros, isbn).editar(titulo, autor);
    }

    void editar(Usuario u, String id, String nome, Membro.Tipo tipo, boolean ativo) {
        administrador(u);
        membro(id).editar(nome, tipo, ativo);
    }

    void condicao(Usuario u, String codigo, Condicao estado) {
        administrador(u);
        buscar(copias, codigo).alterarCondicao(u, estado);
    }

    void remover(Usuario u, String tipo, String id) {
        administrador(u);
        switch (tipo) {
            case "M" -> {
                Membro m = membro(id);
                if (historico.stream().anyMatch(e -> e.membro == m)
                    || reservas.stream().anyMatch(r -> r.membro == m)) m.desativar();
                else membros.remove(id);
            }
            case "E" -> {
                Exemplar e = buscar(copias, id);
                exigir(aberto(e) == null, "Exemplar em empréstimo.");
                if (historico.stream().anyMatch(h -> h.exemplar == e)) {
                    e.alterarCondicao(u, Condicao.INDISPONIVEL);
                } else {
                    e.getLivro().remover(e);
                    copias.remove(id);
                }
            }
            case "L" -> {
                Livro l = buscar(livros, id);
                exigir(l.getExemplares().isEmpty() && reservas.stream().noneMatch(r -> r.livro == l),
                    "Livro com cópias ou reservas vinculadas.");
                livros.remove(id);
            }
            default -> throw new IllegalArgumentException("Tipo inválido.");
        }
    }

    private Emprestimo aberto(Exemplar e) {
        for (Emprestimo h : historico)
            if (h.exemplar == e && h.ativo()) return h;
        return null;
    }

    void consultar(String texto) {
        boolean achou = false;
        for (Livro l : livros.values()) {
            String dados = l.getIsbn() + " | " + l.getTitulo() + " | " + l.getAutor();
            if (!dados.toLowerCase().contains(texto.toLowerCase())) continue;
            achou = true;
            System.out.println(dados);
            for (Exemplar e : l.getExemplares()) {
                String estado = aberto(e) != null ? "emprestado" :
                    e.getCondicao() == Condicao.ADEQUADO ? "disponível" : "bloqueado";
                System.out.println("  " + e.getPatrimonio() + " | " + estado + " | " + e.getCondicao());
            }
        }
        if (!achou) System.out.println("Nenhum livro encontrado.");
    }

    Emprestimo emprestar(Usuario u, String id, String codigo, LocalDate dia) {
        u.exigirPermissao();
        Membro m = membro(id);
        Exemplar e = buscar(copias, codigo);
        exigir(m.ativo(), "Cadastro inativo.");
        long ativos = historico.stream().filter(h -> h.membro == m && h.ativo()).count();
        exigir(ativos < 3, "Limite de três empréstimos.");
        exigir(aberto(e) == null && e.getCondicao() == Condicao.ADEQUADO, "Cópia indisponível.");
        Emprestimo novo = new Emprestimo(m, e, dia);
        historico.add(novo);
        return novo;
    }

    Multa devolver(Usuario u, String codigo, LocalDate dia, Condicao estado) {
        administrador(u);
        Exemplar e = buscar(copias, codigo);
        Emprestimo h = aberto(e);
        exigir(h != null && estado != null, "Confira o empréstimo e a condição.");
        long atraso = h.devolver(dia);
        e.alterarCondicao(u, estado);
        if (atraso == 0) return null;
        Multa multa = new Multa(h, atraso, diaria);
        multas.add(multa);
        return multa;
    }

    Reserva reservar(Membro m, String isbn, LocalDate dia) {
        exigir(membro(m.matricula) == m && m.ativo(), "Cadastro inválido.");
        Livro l = buscar(livros, isbn);
        exigir(l.getExemplares().stream().anyMatch(e -> aberto(e) != null),
            "Nenhum exemplar emprestado.");
        Reserva r = new Reserva(l, m, dia);
        reservas.add(r);
        return r;
    }

    void listar(Usuario u) {
        administrador(u);
        membros.values().forEach(System.out::println);
        historico.forEach(System.out::println);
        for (int i=0; i<reservas.size(); i++) System.out.println("Reserva " + (i+1) + " | " + reservas.get(i));
        for (int i=0; i<multas.size(); i++) System.out.println("Multa " + (i+1) + " | " + multas.get(i));
    }

    void pagar(Usuario u, int numero) {
        administrador(u);
        exigir(numero > 0 && numero <= multas.size(), "Multa inexistente.");
        multas.get(numero-1).pagar();
    }

    void encerrar(Usuario u, int numero, boolean atendida) {
        administrador(u);
        exigir(numero > 0 && numero <= reservas.size(), "Reserva inexistente.");
        reservas.get(numero-1).encerrar(atendida);
    }
}
