import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GerenciadorUsuarios gerenciador = new GerenciadorUsuarios();
        Scanner scanner = new Scanner(System.in);


        gerenciador.carregarDados();

        if(gerenciador.temUsuarios()){
            System.out.println("--Usuarios carregados do arquivo: ---");
            gerenciador.ListarTodos();
            System.out.println("--------------------------------------");
        }

        while (true){
            System.out.println("\n--- SISTEMA DE USUÁRIOS ---");
            System.out.println("1. Adicionar Usuário");
            System.out.println("2. Listar Usuários");
            System.out.println("3. Deletar Usuário (por email)");
            System.out.println("4. Salvar e Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine();

            switch (opcao){
                case "1" -> {
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Idade: ");
                    int idade = Integer.parseInt(scanner.nextLine());

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    gerenciador.adicionar(new Usuario(nome, idade, email));
                    System.out.println("Usuário cadastrado!");
                }
                case "2" -> gerenciador.ListarTodos();
                case "3" -> {
                    System.out.print("Digite o email do usuário a deletar: ");
                    String email = scanner.nextLine();
                    gerenciador.deletar(email);
                }
                case "4" -> {
                    gerenciador.salvarDados();
                    System.out.println("Saindo...");
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }

        }
}