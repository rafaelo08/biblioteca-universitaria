// Rafaelo De Mello Rondon | PB | TP1
public class Main {
    public static void main(String[] args) {
        System.out.println("Biblioteca Universitária | PB - TP1");

        int ativos = 2;
        System.out.println("Empréstimos ativos: " + ativos);

        if (ativos < 0) {
            System.out.println("Quantidade inválida.");
        } else if (ativos < 3) {
            System.out.println("Pelo limite, cabe mais um empréstimo.");
        } else {
            System.out.println("Limite atingido. Não cabe mais um empréstimo.");
        }
    }
}
