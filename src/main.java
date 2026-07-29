import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Equilibra — Cadastro de Usuário ===");
        System.out.println();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("E-mail: ");
        String email = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        Usuario usuario = new Usuario(nome, email, senha);

        if (usuario.cadastrar()) {
            System.out.println();
            System.out.println("Usuário cadastrado com sucesso!");
            System.out.println("ID: " + usuario.getId());
            System.out.println("Nome: " + usuario.getNome());
            System.out.println("E-mail: " + usuario.getEmail());
        } else {
            System.out.println();
            System.out.println("Não foi possível cadastrar o usuário. Verifique os dados e tente novamente.");
        }

        sc.close();
    }
}
