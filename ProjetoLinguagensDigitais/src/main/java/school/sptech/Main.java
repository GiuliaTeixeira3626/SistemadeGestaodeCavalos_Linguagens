package school.sptech;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final BancoDados banco = new BancoDados();

    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1 -> cadastrarProprietario();
                case 2 -> listarProprietarios();
                case 3 -> cadastrarModalidade();
                case 4 -> listarModalidades();
                case 5 -> cadastrarCavaloPadrao();
                case 6 -> cadastrarCavaloMatriz();
                case 7 -> listarCavalos();
                case 8 -> buscarCavalosPorNome();
                case 9 -> cadastrarPremiacao();
                case 10 -> listarPremiacoes();
                case 0 -> System.out.println("Sistema encerrado.");
                default -> System.out.println("Opcao invalida. Tente novamente.");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("       SISTEMA DE GESTAO DE HARAS       ");
        System.out.println("========================================");
        System.out.println("1. Cadastrar Proprietario");
        System.out.println("2. Listar Proprietarios");
        System.out.println("3. Cadastrar Modalidade");
        System.out.println("4. Listar Modalidades");
        System.out.println("5. Cadastrar Cavalo Padrao");
        System.out.println("6. Cadastrar Cavalo Matriz (Heranca)");
        System.out.println("7. Listar Todos os Cavalos");
        System.out.println("8. Buscar Cavalo por Nome");
        System.out.println("9. Cadastrar Premiacao");
        System.out.println("10. Listar Premiacoes");
        System.out.println("0. Sair");
        System.out.println("========================================");
    }

    private static void cadastrarProprietario() {
        System.out.println("\n--- Cadastro de Proprietario ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        Proprietario p = new Proprietario(nome, cpf, telefone);
        banco.cadastrarProprietario(p);
        System.out.println("Proprietario cadastrado com sucesso. ID: " + p.getId());
    }

    private static void listarProprietarios() {
        System.out.println("\n--- Lista de Proprietarios ---");
        List<Proprietario> lista = banco.listarProprietarios();
        if (lista.isEmpty()) {
            System.out.println("Nenhum proprietario cadastrado.");
            return;
        }
        for (Proprietario p : lista) {
            System.out.println(p);
        }
    }

    private static void cadastrarModalidade() {
        System.out.println("\n--- Cadastro de Modalidade ---");
        System.out.print("Nome da Modalidade: ");
        String nome = scanner.nextLine();
        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();

        Modalidade m = new Modalidade(nome, categoria);
        banco.cadastrarModalidade(m);
        System.out.println("Modalidade cadastrada com sucesso. ID: " + m.getId());
    }

    private static void listarModalidades() {
        System.out.println("\n--- Lista de Modalidades ---");
        List<Modalidade> lista = banco.listarModalidades();
        if (lista.isEmpty()) {
            System.out.println("Nenhuma modalidade cadastrada.");
            return;
        }
        for (Modalidade m : lista) {
            System.out.println(m);
        }
    }

    private static void cadastrarCavaloPadrao() {
        System.out.println("\n--- Cadastro de Cavalo Padrao ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Raca: ");
        String raca = scanner.nextLine();
        int idade = lerInteiro("Idade: ");
        double valorBase = lerDouble("Valor Base: ");
        int propId = lerInteiro("ID do Proprietario: ");

        Cavalo c = new Cavalo(nome, raca, idade, valorBase, propId);
        banco.cadastrarCavalo(c);
        System.out.println("Cavalo cadastrado com sucesso. ID: " + c.getId());
    }

    private static void cadastrarCavaloMatriz() {
        System.out.println("\n--- Cadastro de Cavalo Matriz (Filho de Campeoes) ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Raca: ");
        String raca = scanner.nextLine();
        int idade = lerInteiro("Idade: ");
        double valorBase = lerDouble("Valor Base: ");
        int propId = lerInteiro("ID do Proprietario: ");

        System.out.print("Nome do Pai Campeao: ");
        String pai = scanner.nextLine();
        System.out.print("Nome da Mae Campea: ");
        String mae = scanner.nextLine();
        double taxaCobertura = lerDouble("Taxa de Cobertura / Embriao: ");

        CavaloMatriz matriz = new CavaloMatriz(nome, raca, idade, valorBase, propId, pai, mae, taxaCobertura);
        banco.cadastrarCavalo(matriz);
        System.out.println("Cavalo Matriz cadastrado com sucesso. ID: " + matriz.getId());
    }

    private static void listarCavalos() {
        System.out.println("\n--- Lista de Cavalos ---");
        List<Cavalo> lista = banco.listarCavalos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum cavalo cadastrado.");
            return;
        }
        for (Cavalo c : lista) {
            System.out.println(c);
        }
    }

    private static void buscarCavalosPorNome() {
        System.out.print("\nDigite o termo de busca: ");
        String termo = scanner.nextLine();
        List<Cavalo> lista = banco.buscarCavalosPorNome(termo);
        if (lista.isEmpty()) {
            System.out.println("Nenhum cavalo encontrado.");
            return;
        }
        System.out.println("Cavalos encontrados:");
        for (Cavalo c : lista) {
            System.out.println(c);
        }
    }

    private static void cadastrarPremiacao() {
        System.out.println("\n--- Cadastro de Premiacao ---");
        System.out.print("Nome do Evento: ");
        String evento = scanner.nextLine();
        int colocacao = lerInteiro("Colocacao (1 para 1 lugar, etc): ");
        double valorPremio = lerDouble("Valor do Premio: ");
        int cavaloId = lerInteiro("ID do Cavalo: ");
        int modalidadeId = lerInteiro("ID da Modalidade: ");

        Premiacao p = new Premiacao(evento, colocacao, valorPremio, cavaloId, modalidadeId);
        banco.cadastrarPremiacao(p);
        System.out.println("Premiacao cadastrada com sucesso. ID: " + p.getId());
    }

    private static void listarPremiacoes() {
        System.out.println("\n--- Lista de Premiacoes ---");
        List<Premiacao> lista = banco.listarPremiacoes();
        if (lista.isEmpty()) {
            System.out.println("Nenhuma premiacao cadastrada.");
            return;
        }
        for (Premiacao p : lista) {
            System.out.println(p);
        }
    }

    private static int lerInteiro(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Digite um numero inteiro.");
            }
        }
    }

    private static double lerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Digite um numero decimal.");
            }
        }
    }
}
