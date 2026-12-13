import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static CampusLab campusLab = new CampusLab();

    public static void main(String[] args) {

        inicializarDados();

        int opcao;

        do {
            System.out.println("\n===== CAMPUSLAB =====");
            System.out.println("1 - Acessar sistema");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    System.out.print("Informe sua matrícula: ");
                    String matricula = scanner.nextLine();

                    Usuario usuario = campusLab.buscarUsuario(matricula);

                    if (usuario == null) {
                        System.out.println("Usuário não encontrado.");
                    } else if (!usuario.isAtivo()) {
                        System.out.println("Usuário inativo.");
                    } else {
                        System.out.println("Bem-vindo(a), " + usuario.getNome());
                        System.out.println("Perfil: " + usuario.getFuncao());

                        if (usuario instanceof Solicitante) {
                            menuSolicitante((Solicitante) usuario);
                        } else if (usuario instanceof ResponsavelLaboratorio) {
                            menuResponsavel((ResponsavelLaboratorio) usuario);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void inicializarDados() {

        Solicitante aluno1 = new Solicitante(
                "Ana", "1001", "ana@email.com", true);

        Solicitante aluno2 = new Solicitante(
                "Pedro", "1002", "pedro@email.com", false);

        ResponsavelLaboratorio responsavel = new ResponsavelLaboratorio(
                "João", "2001", "joao@email.com", true);

        campusLab.cadastrarUsuario(aluno1);
        campusLab.cadastrarUsuario(aluno2);
        campusLab.cadastrarUsuario(responsavel);

        campusLab.cadastrarEquipamento(responsavel,
                new Equipamento("EQ001", "Notebook",
                        "Notebook para atividades acadêmicas", "Informática"));

        campusLab.cadastrarEquipamento(responsavel,
                new Equipamento("EQ002", "Projetor",
                        "Projetor multimídia", "Audiovisual"));

        campusLab.cadastrarEquipamento(responsavel,
                new Equipamento("EQ003", "Tablet",
                        "Tablet para uso acadêmico", "Informática"));
    }

    private static void menuSolicitante(Solicitante solicitante) {

        int opcao;

        do {
            System.out.println("\n===== MENU DO SOLICITANTE =====");
            System.out.println("1 - Consultar equipamentos");
            System.out.println("2 - Solicitar empréstimo");
            System.out.println("3 - Cancelar solicitação");
            System.out.println("4 - Consultar solicitações e histórico");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro();

            try {
                switch (opcao) {
                    case 1:
                        List<Equipamento> equipamentos = campusLab.consultarEquipamentos();

                        if (equipamentos.isEmpty()) {
                            System.out.println("Não há equipamentos cadastrados.");
                        } else {
                            for (Equipamento equipamento : equipamentos) {
                                System.out.println("\nPatrimônio: " + equipamento.getPatrimonio());
                                System.out.println("Nome: " + equipamento.getNome());
                                System.out.println("Descrição: " + equipamento.getDescricao());
                                System.out.println("Categoria: " + equipamento.getCategoria());
                                System.out.println("Situação: " + equipamento.getSituacao());
                            }
                        }
                        break;

                    case 2:
                        System.out.print("Informe o patrimônio do equipamento: ");
                        String patrimonio = scanner.nextLine();

                        Emprestimo emprestimo = campusLab.solicitarEmprestimo(
                                solicitante, patrimonio);

                        System.out.println("Solicitação realizada com sucesso!");
                        System.out.println("ID: " + emprestimo.getId());
                        System.out.println("Situação: " + emprestimo.getSituacao());
                        break;

                    case 3:
                        System.out.print("Informe o ID da solicitação: ");
                        int id = lerInteiro();

                        campusLab.cancelarSolicitacao(solicitante, id);

                        System.out.println("Solicitação cancelada com sucesso!");
                        break;

                    case 4:
                        if (campusLab.consultarHistorico(solicitante).isEmpty()) {
                            System.out.println("Nenhuma solicitação encontrada.");
                        } else {
                            for (Emprestimo item : campusLab.consultarHistorico(solicitante)) {
                                System.out.println("\nID: " + item.getId());
                                System.out.println("Equipamento: " + item.getEquipamento().getNome());
                                System.out.println("Data da solicitação: " + item.getDataSolicitacao());
                                System.out.println("Situação: " + item.getSituacao());

                                if (item.getDataRetirada() != null) {
                                    System.out.println("Data da retirada: " + item.getDataRetirada());
                                }

                                if (item.getPrazoDevolucao() != null) {
                                    System.out.println("Prazo de devolução: " + item.getPrazoDevolucao());
                                }

                                if (item.getDataDevolucao() != null) {
                                    System.out.println("Data da devolução: " + item.getDataDevolucao());
                                }
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Voltando ao menu inicial...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    private static void menuResponsavel(ResponsavelLaboratorio responsavel) {

        int opcao;

        do {
            System.out.println("\n===== MENU DO RESPONSÁVEL =====");
            System.out.println("1 - Analisar solicitação");
            System.out.println("2 - Registrar retirada");
            System.out.println("3 - Registrar devolução");
            System.out.println("4 - Cadastrar equipamento");
            System.out.println("5 - Iniciar manutenção");
            System.out.println("6 - Finalizar manutenção");
            System.out.println("7 - Consultar movimentações");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro();

            try {
                switch (opcao) {
                    case 1:
                        System.out.println("\nSolicitações pendentes:");

                        for (Emprestimo item : campusLab.consultarMovimentacoes(responsavel)) {
                            if (item.getSituacao() == SituacaoEmprestimo.PENDENTE) {
                                System.out.println("ID: " + item.getId()
                                        + " | Solicitante: " + item.getSolicitante().getNome()
                                        + " | Equipamento: " + item.getEquipamento().getNome());
                            }
                        }

                        System.out.print("Informe o ID da solicitação: ");
                        int idAnalise = lerInteiro();

                        System.out.print("1 - Aprovar | 2 - Rejeitar: ");
                        int decisao = lerInteiro();

                        if (decisao == 1 || decisao == 2) {
                            campusLab.analisarSolicitacao(responsavel, idAnalise, decisao == 1);
                            System.out.println("Solicitação analisada com sucesso!");
                        } else {
                            System.out.println("Opção inválida.");
                        }
                        break;

                    case 2:
                        System.out.println("\nSolicitações aprovadas:");

                        List<Emprestimo> movimentacoesRetirada =
                                campusLab.consultarMovimentacoes(responsavel);

                        for (Emprestimo item : movimentacoesRetirada) {
                            if (item.getSituacao() == SituacaoEmprestimo.APROVADO) {
                                System.out.println("ID: " + item.getId()
                                        + " | Equipamento: " + item.getEquipamento().getNome());
                            }
                        }

                        System.out.print("Informe o ID da solicitação: ");
                        int idRetirada = lerInteiro();

                        campusLab.registrarRetirada(responsavel, idRetirada);

                        System.out.println("Retirada registrada com sucesso!");

                        for (Emprestimo item : movimentacoesRetirada) {
                            if (item.getId() == idRetirada) {
                                System.out.println("Prazo de devolução: " + item.getPrazoDevolucao());
                            }
                        }
                        break;

                    case 3:
                        System.out.println("\nEmpréstimos ativos:");

                        for (Emprestimo item : campusLab.consultarMovimentacoes(responsavel)) {
                            if (item.getSituacao() == SituacaoEmprestimo.ATIVO) {
                                System.out.println("ID: " + item.getId()
                                        + " | Equipamento: " + item.getEquipamento().getNome());
                            }
                        }

                        System.out.print("Informe o ID do empréstimo: ");
                        int idDevolucao = lerInteiro();

                        campusLab.registrarDevolucao(responsavel, idDevolucao);

                        System.out.println("Devolução registrada com sucesso!");
                        break;

                    case 4:
                        System.out.print("Patrimônio: ");
                        String patrimonio = scanner.nextLine();

                        System.out.print("Nome: ");
                        String nome = scanner.nextLine();

                        System.out.print("Descrição: ");
                        String descricao = scanner.nextLine();

                        System.out.print("Categoria: ");
                        String categoria = scanner.nextLine();

                        Equipamento equipamento = new Equipamento(
                                patrimonio, nome, descricao, categoria);

                        campusLab.cadastrarEquipamento(responsavel, equipamento);

                        System.out.println("Equipamento cadastrado com sucesso!");
                        break;

                    case 5:
                        System.out.print("Informe o patrimônio do equipamento: ");
                        String patrimonioInicio = scanner.nextLine();

                        campusLab.iniciarManutencao(responsavel, patrimonioInicio);

                        System.out.println("Manutenção iniciada com sucesso!");
                        break;

                    case 6:
                        System.out.print("Informe o patrimônio do equipamento: ");
                        String patrimonioFim = scanner.nextLine();

                        campusLab.finalizarManutencao(responsavel, patrimonioFim);

                        System.out.println("Manutenção finalizada com sucesso!");
                        break;

                    case 7:
                        if (campusLab.consultarMovimentacoes(responsavel).isEmpty()) {
                            System.out.println("Nenhuma movimentação encontrada.");
                        } else {
                            for (Emprestimo item : campusLab.consultarMovimentacoes(responsavel)) {
                                System.out.println("\nID: " + item.getId());
                                System.out.println("Solicitante: " + item.getSolicitante().getNome());
                                System.out.println("Equipamento: " + item.getEquipamento().getNome());
                                System.out.println("Data da solicitação: " + item.getDataSolicitacao());
                                System.out.println("Situação: " + item.getSituacao());

                                if (item.getDataRetirada() != null) {
                                    System.out.println("Data da retirada: " + item.getDataRetirada());
                                }

                                if (item.getPrazoDevolucao() != null) {
                                    System.out.println("Prazo de devolução: " + item.getPrazoDevolucao());
                                }

                                if (item.getDataDevolucao() != null) {
                                    System.out.println("Data da devolução: " + item.getDataDevolucao());
                                }
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Voltando ao menu inicial...");
                        break;

                    default:
                        System.out.println("Opção inválida.");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    private static int lerInteiro() {

        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            scanner.nextLine();
        }

        int numero = scanner.nextInt();
        scanner.nextLine();

        return numero;
    }
}
