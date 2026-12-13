public class Equipamento {

    private String patrimonio;
    private String nome;
    private String descricao;
    private String categoria;
    private SituacaoEquipamento situacao;

    public Equipamento(String patrimonio, String nome, String descricao, String categoria) {
        this.patrimonio = patrimonio;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.situacao = SituacaoEquipamento.DISPONIVEL;
    }

    public String getPatrimonio() {
        return patrimonio;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public SituacaoEquipamento getSituacao() {
        return situacao;
    }

    public boolean isDisponivel() {
        return situacao == SituacaoEquipamento.DISPONIVEL;
    }

    public void alterarSituacao(SituacaoEquipamento situacao) {
        this.situacao = situacao;
    }
}