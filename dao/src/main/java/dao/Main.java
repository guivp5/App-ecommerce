package dao;

import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("===============================================");
        System.out.println("======= ABA DE VISUALIZACAO DE DATABASE =======");
        System.out.println("===============================================");

        Scanner entrada = new Scanner(System.in);

        // Entrada no Banco de Dados
        System.out.println("Digite o nome do seu banco de dados:");
        String bancoDeDados = entrada.nextLine();

        System.out.println("Digite o usuario ('root' é o padrão):");
        String usuario = entrada.nextLine();

        System.out.println("Digite sua senha: ");
        String senha = entrada.nextLine();

        // ✅ Criar conexão com os dados fornecidos
        ConexaoDeProdutos conexaoProdutos = new ConexaoDeProdutos(bancoDeDados, usuario, senha);

        int escolhaMenu = 0;

        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Listar todas as tabelas do banco");
            System.out.println("2. Visualizar dados de uma tabela");
            System.out.println("3. Consultar produtos");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            escolhaMenu = entrada.nextInt();
            entrada.nextLine();  // Limpar buffer

            switch (escolhaMenu) {
                case 1:
                    listarTabelas(conexaoProdutos);
                    break;
                case 2:
                    visualizarTabela(conexaoProdutos, entrada);
                    break;
                case 3:
                    consultarProdutos(conexaoProdutos);
                    break;
                case 4:
                    System.out.println("Saindo... Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (escolhaMenu != 4);

        entrada.close();
    }

    private static void listarTabelas(ConexaoDeProdutos conexaoProdutos) {
        System.out.println("\n--- TABELAS DO BANCO ---");
        List<String> tabelas = conexaoProdutos.listarTabelas();

        if (tabelas.isEmpty()) {
            System.out.println("Nenhuma tabela encontrada!");
        } else {
            for (String tabela : tabelas) {
                System.out.println("• " + tabela);
            }
        }
    }

    private static void visualizarTabela(ConexaoDeProdutos conexaoProdutos, Scanner entrada) {
        System.out.print("Digite o nome da tabela que deseja visualizar: ");
        String nomeTabela = entrada.nextLine();

        System.out.println("\n--- DADOS DA TABELA: " + nomeTabela + " ---");
        List<String> dados = conexaoProdutos.visualizarTabela(nomeTabela);

        for (String linha : dados) {
            System.out.println(linha);
        }
    }

    private static void consultarProdutos(ConexaoDeProdutos conexaoProdutos) {
        System.out.println("\n--- CONSULTA DE PRODUTOS ---");
        // Aqui você usaria o DAOProdutos quando criar
        List<String> produtos = conexaoProdutos.buscarProdutos();

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto encontrado ou tabela não existe!");
        } else {
            for (String produto : produtos) {
                System.out.println(produto);
            }
        }
    }
}