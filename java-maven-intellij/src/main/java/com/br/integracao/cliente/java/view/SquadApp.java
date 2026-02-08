package com.br.integracao.cliente.java.view;

import com.br.integracao.cliente.java.controller.SquadController;
import com.br.integracao.cliente.java.model.DatabaseManager;
import com.br.integracao.cliente.java.model.SquadMember;

import java.util.List;
import java.util.Scanner;


public class SquadApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final SquadController controller = new SquadController();

    public static void main(String[] args) {
        DatabaseManager.criarTabela();
        exibirMenu();
    }

    private static void exibirMenu() {
        while(true) {
            System.out.println("\nMenu:");
            System.out.println("1. Cadastrar Integrante");
            System.out.println("2. Listar Integrantes");
            System.out.println("3. Atualizar Integrante");
            System.out.println("4. Deletar Integrante");
            System.out.println("5. Buscar Integrante");
            System.out.println("6. Sair");
            System.out.print("Escolha a opção: ");

            String opcao = scanner.nextLine();
            switch (opcao) {
                case "1" -> cadastrar();
                case "2" -> listar();
                case "3" -> atualizar();
                case "4" -> deletar();
                case "5" -> buscar();
                case "6" -> {
                    System.out.println("Saindo...");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Opção Inválida, tente novamente.");
            }
        }
    }

    private static void buscar() {
        System.out.println("\n Buscar Integrante");

        System.out.print("ID do Integrante (deixe vazio para prosseguir): ");
        String idInput = scanner.nextLine().trim();
        Integer id = idInput.isEmpty() ? null : Integer.parseInt(idInput);

        System.out.print("Nome do Integrante (deixe vazio para prosseguir): ");
        String nome = scanner.nextLine().trim();
        if(nome.isEmpty()) nome = null;

        System.out.print("Tempo de Empresa (deixe vazio para prosseguir): ");
        String tempoInput = scanner.nextLine().trim();
        Integer tempo = tempoInput.isEmpty() ? null : Integer.parseInt(tempoInput);

        System.out.print("Squad do Integrante (deixe vazio para prosseguir): ");
        String squad = scanner.nextLine().trim();
        if(squad.isEmpty()) squad = null;

        System.out.print("Função do Integrante (deixe vazio para prosseguir): ");
        String funcao = scanner.nextLine().trim();
        if(funcao.isEmpty()) funcao = null;

        List<SquadMember> integrantes = controller.buscarIntegrante(id, nome, tempo, squad, funcao);

        if(integrantes.isEmpty()) {
            System.out.println("Nenhum integrante encontrado com os filtros informados.");
        } else {
            System.out.println("\nResultados da busca:");
            for(SquadMember member : integrantes) {
                System.out.println(member);
            }
        }
    }

    private static void cadastrar() {
        System.out.println("\n Cadastrar novo integrante");

        String nome;
        do {
            System.out.print("Nome: ");
            nome = scanner.nextLine().trim();
            if (!controller.validarTexto(nome)) {
                System.out.println("Nome inválido. Deve conter apenas letras.");
            }
        } while (!controller.validarTexto(nome));

        int tempo = 0;
        while(true) {
            try {
                System.out.print("Tempo de Empresa (anos): ");
                tempo = Integer.parseInt(scanner.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.println("Tempo de empresa inválido. Deve ser um número inteiro.");
            }
        }

        String squad;
        do {
            System.out.print("Squad: ");
            squad = scanner.nextLine().trim();
            if (!controller.validarTexto(squad)) {
                System.out.print("Squad inválido. Deve conter apenas letras.\n");
            }
        } while (!controller.validarTexto(squad));

        String funcao;
        do {
            System.out.print("Função: ");
            funcao = scanner.nextLine().trim();
            if (!controller.validarTexto(funcao)) {
                System.out.print("Função inválida. Deve conter apenas letras.\n");
            }
        } while (!controller.validarTexto(funcao));

        SquadMember member = new SquadMember(0, nome, tempo, squad, funcao);
        int novoId = controller.cadastrarIntegrante(member);

        if(novoId != -1) {
            System.out.println("Integrante cadastrado com sucesso! ID: " + novoId);
        } else {
            System.out.println("Erro ao cadastrar integrante.");
        }
    }

    private static void listar() {
        List<SquadMember> integrantes = controller.listar();
        System.out.println("\nIntegrantes Cadastrados:");
        for (SquadMember member : integrantes) {
            System.out.println((member));
        }
    }

    private static void atualizar() {
        System.out.print("ID do Integrante: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id <= 0 || controller.validarId(id)) {
            System.out.println("ID inválido. Tente novamente.");
            return;
        }

        System.out.print("Nome (deixe vazio para não alterar): ");
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) nome = null;
        else if (controller.validarTexto(nome)) {
            System.out.println("Nome inválido. Deve conter apenas letras.");
            return;
        }

        System.out.print("Tempo de Empresa (anos): ");
        String tempoInput = scanner.nextLine().trim();
        Integer tempo = null;
        if (!tempoInput.isEmpty()) {
            try {
                tempo = Integer.parseInt(tempoInput);
            } catch (NumberFormatException e) {
                System.out.println("Tempo de empresa inválido. Tente novamente.");
                return;
            }
        }

        System.out.print("Squad (deixe vazio para não alterar): ");
        String squad = scanner.nextLine().trim();
        if (squad.isEmpty()) squad = null;
        else if(controller.validarTexto(squad)) {
            System.out.println("Squad inválido. Deve conter apenas letras.");
            return;
        }

        System.out.print("Função (deixe vazio para não alterar): ");
        String funcao = scanner.nextLine().trim();
        if (funcao.isEmpty()) funcao = null;
        else if(controller.validarTexto(funcao)) {
            System.out.println("Função inválida. Deve conter apenas letras.");
            return;
        }

        if(nome == null && tempo == null && squad == null && funcao == null) {
            System.out.println("Nenhuma informação foi alterada.");
            return;
        }

        SquadMember member = new SquadMember(id, nome, (tempo != null) ? tempo: 0, squad, funcao);
        controller.atualizarIntegrante(member);
    }

    private static void deletar() {
        System.out.print("ID do Integrante: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id <= 0 || controller.validarId(id)) {
            System.out.println("ID inválido. Tente novamente.");
            return;
        }
        controller.deletarIntegrante(id);
    }
}