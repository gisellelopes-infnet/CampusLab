import java.util.ArrayList;
import java.util.List;

public class CampusLab {

    private ArrayList<Usuario> usuarios;
    private ArrayList<Equipamento> equipamentos;
    private ArrayList<Emprestimo> emprestimos;
    private int proximoId;

    public CampusLab() {
        usuarios = new ArrayList<>();
        equipamentos = new ArrayList<>();
        emprestimos = new ArrayList<>();
        proximoId = 1;
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (buscarUsuario(usuario.getMatricula()) != null) {
            throw new IllegalArgumentException("Matrícula já cadastrada.");
        }

        usuarios.add(usuario);
    }

    public Usuario buscarUsuario(String matricula) {
        for (Usuario usuario : usuarios) {
            if (usuario.getMatricula().equals(matricula)) {
                return usuario;
            }
        }

        return null;
    }

    public Equipamento buscarEquipamento(String patrimonio) {
        for (Equipamento equipamento : equipamentos) {
            if (equipamento.getPatrimonio().equals(patrimonio)) {
                return equipamento;
            }
        }

        return null;
    }

    public List<Equipamento> consultarEquipamentos() {
        return new ArrayList<>(equipamentos);
    }

    private Emprestimo buscarEmprestimo(int id) {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getId() == id) {
                return emprestimo;
            }
        }

        return null;
    }

    private void validarSolicitante(Solicitante solicitante) {
        if (solicitante == null) {
            throw new IllegalArgumentException("Solicitante inválido.");
        }

        if (buscarUsuario(solicitante.getMatricula()) != solicitante) {
            throw new IllegalArgumentException("Solicitante não cadastrado.");
        }

        if (!solicitante.isAtivo()) {
            throw new IllegalArgumentException("Solicitante inativo.");
        }
    }

    private void validarResponsavel(ResponsavelLaboratorio responsavel) {
        if (responsavel == null) {
            throw new IllegalArgumentException("Responsável inválido.");
        }

        if (buscarUsuario(responsavel.getMatricula()) != responsavel) {
            throw new IllegalArgumentException("Responsável não cadastrado.");
        }

        if (!responsavel.isAtivo()) {
            throw new IllegalArgumentException("Responsável inativo.");
        }
    }

    private int contarOperacoes(Solicitante solicitante) {
        int quantidade = 0;

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getSolicitante() == solicitante) {
                SituacaoEmprestimo situacao = emprestimo.getSituacao();

                if (situacao == SituacaoEmprestimo.PENDENTE
                        || situacao == SituacaoEmprestimo.ATIVO) {
                    quantidade++;
                }
            }
        }

        return quantidade;
    }

    private boolean possuiAtraso(Solicitante solicitante) {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getSolicitante() == solicitante
                    && emprestimo.isAtrasado()) {
                return true;
            }
        }

        return false;
    }

    public void cadastrarEquipamento(ResponsavelLaboratorio responsavel,
                                     Equipamento equipamento) {
        validarResponsavel(responsavel);

        if (buscarEquipamento(equipamento.getPatrimonio()) != null) {
            throw new IllegalArgumentException("Patrimônio já cadastrado.");
        }

        equipamentos.add(equipamento);
    }

    public Emprestimo solicitarEmprestimo(Solicitante solicitante,
                                          String patrimonio) {
        validarSolicitante(solicitante);

        if (possuiAtraso(solicitante)) {
            throw new IllegalArgumentException("Solicitante possui empréstimo atrasado.");
        }

        if (contarOperacoes(solicitante) >= 2) {
            throw new IllegalArgumentException("Limite de empréstimos atingido.");
        }

        Equipamento equipamento = buscarEquipamento(patrimonio);

        if (equipamento == null) {
            throw new IllegalArgumentException("Equipamento não encontrado.");
        }

        if (!equipamento.isDisponivel()) {
            throw new IllegalArgumentException("Equipamento indisponível.");
        }

        Emprestimo emprestimo = new Emprestimo(proximoId, solicitante, equipamento);

        emprestimos.add(emprestimo);
        proximoId++;

        equipamento.alterarSituacao(SituacaoEquipamento.RESERVADO);

        return emprestimo;
    }

    public void cancelarSolicitacao(Solicitante solicitante, int id) {
        validarSolicitante(solicitante);

        Emprestimo emprestimo = buscarEmprestimo(id);

        if (emprestimo == null) {
            throw new IllegalArgumentException("Solicitação não encontrada.");
        }

        if (emprestimo.getSolicitante() != solicitante) {
            throw new IllegalArgumentException("Esta solicitação pertence a outro usuário.");
        }

        if (emprestimo.getSituacao() != SituacaoEmprestimo.PENDENTE) {
            throw new IllegalArgumentException("Esta solicitação não pode ser cancelada.");
        }

        emprestimo.cancelar();
        emprestimo.getEquipamento().alterarSituacao(SituacaoEquipamento.DISPONIVEL);
    }

    public void analisarSolicitacao(ResponsavelLaboratorio responsavel,
                                    int id, boolean aprovado) {
        validarResponsavel(responsavel);

        Emprestimo emprestimo = buscarEmprestimo(id);

        if (emprestimo == null) {
            throw new IllegalArgumentException("Solicitação não encontrada.");
        }

        if (emprestimo.getSituacao() != SituacaoEmprestimo.PENDENTE) {
            throw new IllegalArgumentException("A solicitação não está pendente.");
        }

        if (aprovado) {
            emprestimo.aprovar();
        } else {
            emprestimo.rejeitar();
            emprestimo.getEquipamento().alterarSituacao(SituacaoEquipamento.DISPONIVEL);
        }
    }

    public void registrarRetirada(ResponsavelLaboratorio responsavel, int id) {
        validarResponsavel(responsavel);

        Emprestimo emprestimo = buscarEmprestimo(id);

        if (emprestimo == null) {
            throw new IllegalArgumentException("Empréstimo não encontrado.");
        }

        if (emprestimo.getSituacao() != SituacaoEmprestimo.APROVADO) {
            throw new IllegalArgumentException("A solicitação não está aprovada.");
        }

        if (contarOperacoes(emprestimo.getSolicitante()) >= 2) {
            throw new IllegalArgumentException("Limite de empréstimos atingido.");
        }

        emprestimo.registrarRetirada();
        emprestimo.getEquipamento().alterarSituacao(SituacaoEquipamento.EMPRESTADO);
    }

    public void registrarDevolucao(ResponsavelLaboratorio responsavel, int id) {
        validarResponsavel(responsavel);

        Emprestimo emprestimo = buscarEmprestimo(id);

        if (emprestimo == null) {
            throw new IllegalArgumentException("Empréstimo não encontrado.");
        }

        if (emprestimo.getSituacao() != SituacaoEmprestimo.ATIVO) {
            throw new IllegalArgumentException("O empréstimo não está ativo.");
        }

        emprestimo.registrarDevolucao();
        emprestimo.getEquipamento().alterarSituacao(SituacaoEquipamento.DISPONIVEL);
    }

    public void iniciarManutencao(ResponsavelLaboratorio responsavel,
                                  String patrimonio) {
        validarResponsavel(responsavel);

        Equipamento equipamento = buscarEquipamento(patrimonio);

        if (equipamento == null) {
            throw new IllegalArgumentException("Equipamento não encontrado.");
        }

        if (!equipamento.isDisponivel()) {
            throw new IllegalArgumentException("Equipamento indisponível para manutenção.");
        }

        equipamento.alterarSituacao(SituacaoEquipamento.MANUTENCAO);
    }

    public void finalizarManutencao(ResponsavelLaboratorio responsavel,
                                    String patrimonio) {
        validarResponsavel(responsavel);

        Equipamento equipamento = buscarEquipamento(patrimonio);

        if (equipamento == null) {
            throw new IllegalArgumentException("Equipamento não encontrado.");
        }

        if (equipamento.getSituacao() != SituacaoEquipamento.MANUTENCAO) {
            throw new IllegalArgumentException("O equipamento não está em manutenção.");
        }

        equipamento.alterarSituacao(SituacaoEquipamento.DISPONIVEL);
    }

    public List<Emprestimo> consultarHistorico(Solicitante solicitante) {
        validarSolicitante(solicitante);

        List<Emprestimo> historico = new ArrayList<>();

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getSolicitante() == solicitante) {
                historico.add(emprestimo);
            }
        }

        return historico;
    }

    public List<Emprestimo> consultarMovimentacoes(ResponsavelLaboratorio responsavel) {
        validarResponsavel(responsavel);

        return new ArrayList<>(emprestimos);
    }
}