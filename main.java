import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import connection.Database;

public class main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int escolha;
        do {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Listar usuários");
            System.out.println("2. Inserir usuário");
            System.out.println("3. Deletar usuário");
            System.out.println("4. Atualizar usuário");
            System.out.println("5. Loja");
            System.out.println("0. Sair");
            System.out.print("\nOpção: ");
            escolha = scanner.nextInt();
            scanner.nextLine();

            switch (escolha) {
                case 1:
                    ListarUsuarios(args);
                    break;
                case 2:
                    inserirUsuario(args);
                    break;
                case 3:
                    deletarUsuario(args);
                    break;
                case 4:
                    atualizarUsuario(args);
                    break;
                case 5:
                    System.out.print("Digite o email do usuário para entrar na loja: ");
                    String emailLoja = scanner.nextLine();
                    Usuario usuarioLogado = buscarUsuarioPorEmail(emailLoja);

                    if (usuarioLogado != null) {
                        Abrirloja(usuarioLogado, scanner);
                    } else {
                        System.out.println("Usuário não encontrado!");
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (escolha != 0);
    }

    public static Usuario buscarUsuarioPorEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (Connection connection = Database.getInstance().getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, email);
            ResultSet result = statement.executeQuery();

            if (result.next()) {
                String nome = result.getString("nome");
                double saldo = result.getDouble("saldo");
                return new Usuario(nome, email, saldo);
            }
        } catch (SQLException ex) {
            System.err.println("Erro ao buscar usuário: " + ex.getMessage());
        }
        return null;
    }

    public static void ListarUsuarios(String[] args) {
        List<Usuario> usuarios = new ArrayList<>();
        try {
            Connection connection = Database.getInstance().getConnection();
            PreparedStatement statement = connection.prepareStatement("SELECT * FROM users");
            ResultSet result = statement.executeQuery();
            while (result.next()) {
                String nome = result.getString("nome");
                String email = result.getString("email");
                double saldo = result.getDouble("saldo");
                usuarios.add(new Usuario(nome, email, saldo));
            }
        } catch (RuntimeException ex) {
            System.err.println(ex.getMessage());
            return;
        } catch (SQLException ex) {
            System.err.println("Erro ao consultar o banco: " + ex.getMessage());
            return;
        }
        usuarios.forEach(usuario -> {
            System.out.println("\nNome: " + usuario.getNome() + " | Email: " + usuario.getEmail() + " | Saldo: R$ "
                    + usuario.getSaldo());
        });
    }

    public static void inserirUsuario(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o nome do usuário: ");
        String nome = scanner.nextLine();
        System.out.print("Digite o email do usuário: ");
        String email = scanner.nextLine();

        System.out.print("Digite o saldo do usuário: ");
        double saldo = Double.parseDouble(scanner.nextLine().replace(',', '.'));

        Usuario novoUsuario = new Usuario(nome, email, saldo);
        register register = new register();
        boolean inserido = register.inserir(novoUsuario);

        if (inserido) {
            System.out.println("Usuário inserido com sucesso!");
        } else {
            System.out.println("Falha ao inserir usuário.");
        }
    }

    public static void deletarUsuario(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o email válido para deletar o usuário: ");
        String email = scanner.nextLine();

        Usuario novoUsuario = new Usuario(email);

        delete deletarDao = new delete();
        boolean deletado = deletarDao.deletar(novoUsuario);

        if (deletado) {
            System.out.println("Usuário deletado com sucesso");
        } else {
            System.out.println("Falha ao deletar o usuário");
        }
    }

    public static void atualizarUsuario(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o email válido do usuário: ");
        String email = scanner.nextLine();

        System.out.println("Digite o novo nome: ");
        String nome = scanner.nextLine();

        double saldo = 0.0;
        boolean saldoValido = false;

        while (!saldoValido) {
            System.out.println("Digite o novo saldo: ");
            String entrada = scanner.nextLine().trim();

            try {
                saldo = Double.parseDouble(entrada.replace(',', '.'));
                saldoValido = true;
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido! Digite um número válido para o saldo (ex: 1500.50 ou 1500,50).");
            }
        }

        Usuario novoUsuario = new Usuario(nome, email, saldo);

        update updatedao = new update();
        boolean atualizado = updatedao.updateUsuário(novoUsuario);

        if (atualizado) {
            System.out.println("Usuário atualizado com sucesso!");
        } else {
            System.out.println("Falha ao atualizar o usuário.");
        }
    }

    public static void Abrirloja(Usuario usuarioLogado, Scanner scanner) {
        System.out.println("\n=== Loja ===");
        System.out.println("Usuário: " + usuarioLogado.getNome());
        System.out.println("Saldo Atual: R$ " + usuarioLogado.getSaldo());
        System.out.println("\nEscolha um Produto:");
        System.out.println("1. Playstation 5 | Preço: 200");
        System.out.println("2. Xbox series S  | Preço: 250");
        System.out.println("3. Steam Deck     | Preço: 300");
        System.out.println("4. Switch 2       | Preço: 350");
        System.out.println("0. Sair");
        System.out.print("\nOpção: ");

        int opcao = scanner.nextInt();
        scanner.nextLine();

        String nomeProduto = "";
        double preco = 0.0;

        if (opcao == 0) {
            System.out.println("Saindo da loja...");
            return;
        } else if (opcao == 1) {
            preco = 200;
            nomeProduto = "Playstation 5";
        } else if (opcao == 2) {
            preco = 250;
            nomeProduto = "Xbox series S";
        } else if (opcao == 3) {
            preco = 300;
            nomeProduto = "Steam Deck";
        } else if (opcao == 4) {
            preco = 350;
            nomeProduto = "Switch 2";
        } else {
            System.out.println("Opção inválida!");
            return;
        }

        if (usuarioLogado.getSaldo() >= preco) {

            double novoSaldo = usuarioLogado.getSaldo() - preco;
            usuarioLogado.setSaldo(novoSaldo);

            update updatedao = new update();
            boolean sucesso = updatedao.updateUsuário(usuarioLogado);

            if (sucesso) {
                System.out.println("\nCompra realizada com sucesso!");
                System.out.println("Você adquiriu: " + nomeProduto);
                System.out.println("Novo saldo de " + usuarioLogado.getEmail() + ": R$ " + usuarioLogado.getSaldo());
            } else {
                System.out.println("\nErro ao processar o pagamento no banco de dados.");
            }

        } else {
            System.out.println("\nSaldo insuficiente!");
            System.out.println("Preço do produto: R$ " + preco);
            System.out.println("Seu saldo atual: R$ " + usuarioLogado.getSaldo());
        }
    }
}