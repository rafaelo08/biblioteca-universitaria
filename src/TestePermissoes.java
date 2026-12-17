// Rafaelo De Mello Rondon | PB | TP2
public class TestePermissoes {
    public static void main(String[] args) {
        Usuario[] usuarios = {new Membro("Ana", "A1", Membro.Tipo.ALUNO), new Bibliotecario("Lucas")};
        for (Usuario usuario : usuarios) {
            boolean autorizado;
            try {
                usuario.exigirPermissao();
                autorizado = true;
                System.out.println(usuario.getNome() + " pode confirmar a retirada.");
            } catch (SecurityException erro) {
                autorizado = false;
                System.out.println(usuario.getNome() + " recebeu a mensagem " + erro.getMessage());
            }
            if (autorizado != (usuario == usuarios[1])) {
                throw new AssertionError("Permissão incorreta");
            }
        }
        try {
            new Membro(" ", "A1", Membro.Tipo.ALUNO);
            throw new AssertionError("Nome vazio aceito");
        } catch (IllegalArgumentException esperado) {
            System.out.println("Nome vazio recusado.");
        }
    }
}
