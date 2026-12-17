// Rafaelo De Mello Rondon | PB | TP2
import java.time.*;
import java.util.*;

public class Main {
    static final java.time.format.DateTimeFormatter FORMATO = java.time.format.DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(java.time.format.ResolverStyle.STRICT);
    private static final Scanner entrada = new Scanner(System.in);
    private static final Biblioteca b = new Biblioteca();
    private static final Bibliotecario admin = new Bibliotecario("Lucas");
    private static final List<String> pedidos = new ArrayList<>();

    static String ler(String campo) {
        System.out.print(campo + " > ");
        return entrada.nextLine().strip();
    }
    static String id() { return ler("Matrícula"); }
    static String codigo() { return ler("Patrimônio"); }
    static String isbn() { return ler("ISBN"); }
    static int numero() { return Integer.parseInt(ler("Número")); }
    static boolean sim(String pergunta) {
        return switch (ler(pergunta + " (S/N)").toUpperCase()) {
            case "S" -> true;
            case "N" -> false;
            default -> throw new IllegalArgumentException("Digite S ou N.");
        };
    }
    static LocalDate data() {
        String s = ler("Data DD/MM/AAAA ou Enter para hoje");
        return s.isEmpty() ? LocalDate.now() : LocalDate.parse(s, FORMATO);
    }
    static Condicao estado() {
        return Condicao.valueOf(ler("ADEQUADO, DANIFICADO ou INDISPONIVEL").toUpperCase());
    }
    static Membro.Tipo tipo() {
        return Membro.Tipo.valueOf(ler("ALUNO, PROFESSOR ou FUNCIONARIO").toUpperCase());
    }

    public static void main(String[] args) {
        b.cadastrar(admin, new Livro("Java na biblioteca", "Autor de teste", "9780000000002"));
        for (int i=1; i<=5; i++) b.adicionar(admin, "9780000000002", "00"+i);
        b.cadastrar(admin, new Membro("Ana", "A1", Membro.Tipo.ALUNO));
        b.cadastrar(admin, new Membro("Paulo", "P1", Membro.Tipo.PROFESSOR));
        System.out.println("Demonstração local | A1 e P1 | 001 a 005 | ISBN 9780000000002");
        Usuario perfil = admin;
        while (true) {
            System.out.println("\nPerfil " + perfil.getNome() + " | 0 Sair  1 Consultar  2 Trocar perfil");
            if (perfil instanceof Membro)
                System.out.println("3 Reservar  4 Solicitar empréstimo  5 Solicitar devolução");
            else
                System.out.println("""
                    6 Emprestar   7 Devolver   8 Listar registros e pedidos
                    9 Encerrar reserva   10 Pagar multa   11 Novo livro   12 Novo exemplar
                    13 Novo membro   14 Editar livro   15 Alterar condição   16 Editar membro
                    17 Remover ou desativar   18 Baixar pedido já analisado""");
            try {
                String op = ler("Opção");
                if (op.equals("0")) return;
                if (op.equals("1")) { b.consultar(ler("Título, autor, ISBN ou Enter")); continue; }
                if (op.equals("2")) {
                    String chave = ler("Matrícula ou Enter para bibliotecário");
                    perfil = chave.isEmpty() ? admin : b.membro(chave);
                    continue;
                }
                if (perfil instanceof Membro m) {
                    switch (op) {
                        case "3" -> System.out.println(b.reservar(m, isbn(), data()));
                        case "4", "5" -> {
                            if (op.equals("4") && !m.ativo()) throw new IllegalArgumentException("Cadastro inativo.");
                            pedidos.add(m.matricula + (op.equals("4") ? " retirada " : " devolução ") + codigo());
                            System.out.println("Pedido anotado para conferência.");
                        }
                        default -> throw new IllegalArgumentException("Opção inválida.");
                    }
                    continue;
                }
                switch (op) {
                    case "6" -> System.out.println(b.emprestar(perfil, id(), codigo(), data()));
                    case "7" -> {
                        Multa multa = b.devolver(perfil, codigo(), data(), estado());
                        System.out.println(multa == null ? "Sem multa." : multa);
                    }
                    case "8" -> {
                        b.listar(perfil);
                        for (int i=0; i<pedidos.size(); i++)
                            System.out.println("Pedido " + (i+1) + " | " + pedidos.get(i));
                    }
                    case "9" -> b.encerrar(perfil, numero(), sim("Atendida? N cancela"));
                    case "10" -> b.pagar(perfil, numero());
                    case "11" -> b.cadastrar(perfil, new Livro(ler("Título"), ler("Autor"), isbn()));
                    case "12" -> b.adicionar(perfil, isbn(), codigo());
                    case "13" -> b.cadastrar(perfil, new Membro(ler("Nome"), id(), tipo()));
                    case "14" -> b.editar(perfil, isbn(), ler("Título"), ler("Autor"));
                    case "15" -> b.condicao(perfil, codigo(), estado());
                    case "16" -> b.editar(perfil, id(), ler("Nome"), tipo(), sim("Ativo?"));
                    case "17" -> b.remover(perfil, ler("L livro, E exemplar, M membro").toUpperCase(), ler("Identificador"));
                    case "18" -> {
                        int n = numero();
                        if (n < 1 || n > pedidos.size()) throw new IllegalArgumentException("Pedido inexistente.");
                        pedidos.remove(n-1);
                    }
                    default -> throw new IllegalArgumentException("Opção inválida.");
                }
                System.out.println("Concluído.");
            } catch (NoSuchElementException fim) {
                return;
            } catch (DateTimeException erro) {
                System.out.println("Confira a data e use DD/MM/AAAA.");
            } catch (NumberFormatException erro) {
                System.out.println("Digite um número inteiro.");
            } catch (IllegalArgumentException | SecurityException | IllegalStateException erro) {
                System.out.println("Confira os dados. " + erro.getMessage());
            }
        }
    }
}
