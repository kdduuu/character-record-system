
package br.com.demonslayer;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        CatalogoPersonagens catalogo = new CatalogoPersonagens();
        DadosPersonagens.carregar(catalogo);

        try (Scanner scanner = new Scanner(System.in)) {

            boolean executando = true;

            while (executando) {

                exibirMenu(catalogo.quantidade());

                if (!scanner.hasNextLine()) {
                    break;
                }

                String opcao = scanner.nextLine().strip();

                switch (opcao) {
                    case "1" -> catalogo.listar();

                    case "2" -> catalogo.listarPorCategoria(
                            CacadorDeOnis.class);

                    case "3" -> catalogo.listarPorCategoria(
                            Hashira.class);

                    case "4" -> catalogo.listarPorCategoria(
                            Oni.class);

                    case "5" -> catalogo.listarPorCategoria(
                            LuaSuperior.class);

                    case "6" -> catalogo.listarPorCategoria(
                            LuaInferior.class);

                    case "7" -> {
                        System.out.print("Informe o nome: ");

                        if (scanner.hasNextLine()) {
                            catalogo.buscarPorNome(scanner.nextLine());
                        }
                    }

                    case "0" -> {
                        executando = false;
                        System.out.println("Sistema encerrado.");
                    }

                    default -> System.out.println(
                            "Opção inválida. Tente novamente.");
                }
            }
        }
    }

    private static void exibirMenu(int quantidade) {

        System.out.println();
        System.out.println("==================================");
        System.out.println("    DEMON SLAYER RECORD SYSTEM");
        System.out.println("==================================");
        System.out.println("Personagens cadastrados: " + quantidade);
        System.out.println();
        System.out.println("[1] Listar todos os personagens");
        System.out.println("[2] Consultar caçadores");
        System.out.println("[3] Consultar Hashiras");
        System.out.println("[4] Consultar Onis");
        System.out.println("[5] Consultar Luas Superiores");
        System.out.println("[6] Consultar Luas Inferiores");
        System.out.println("[7] Pesquisar por nome");
        System.out.println("[0] Sair");
        System.out.println("==================================");
        System.out.print("Escolha uma opção: ");
    }
}
