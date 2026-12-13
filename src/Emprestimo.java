import java.time.LocalDate;

public class Emprestimo {

    private int id;
    private Solicitante solicitante;
    private Equipamento equipamento;
    private LocalDate dataSolicitacao;
    private LocalDate dataRetirada;
    private LocalDate prazoDevolucao;
    private LocalDate dataDevolucao;
    private SituacaoEmprestimo situacao;

    public Emprestimo(int id, Solicitante solicitante, Equipamento equipamento) {
        this.id = id;
        this.solicitante = solicitante;
        this.equipamento = equipamento;
        this.dataSolicitacao = LocalDate.now();
        this.situacao = SituacaoEmprestimo.PENDENTE;
    }

    public int getId() {
        return id;
    }

    public Solicitante getSolicitante() {
        return solicitante;
    }

    public Equipamento getEquipamento() {
        return equipamento;
    }

    public LocalDate getDataSolicitacao() {
        return dataSolicitacao;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public LocalDate getPrazoDevolucao() {
        return prazoDevolucao;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public SituacaoEmprestimo getSituacao() {
        return situacao;
    }

    public void aprovar() {
        situacao = SituacaoEmprestimo.APROVADO;
    }

    public void rejeitar() {
        situacao = SituacaoEmprestimo.REJEITADO;
    }

    public void cancelar() {
        situacao = SituacaoEmprestimo.CANCELADO;
    }

    public void registrarRetirada() {
        dataRetirada = LocalDate.now();
        prazoDevolucao = dataRetirada.plusDays(7);
        situacao = SituacaoEmprestimo.ATIVO;
    }

    public void registrarDevolucao() {
        dataDevolucao = LocalDate.now();
        situacao = SituacaoEmprestimo.FINALIZADO;
    }

    public boolean isAtrasado() {
        return situacao == SituacaoEmprestimo.ATIVO
                && prazoDevolucao != null
                && LocalDate.now().isAfter(prazoDevolucao);
    }
}
