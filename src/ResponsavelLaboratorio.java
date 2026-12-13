public class ResponsavelLaboratorio extends Usuario {

    public ResponsavelLaboratorio(String nome, String matricula, String email, boolean ativo) {
        super(nome, matricula, email, ativo);
    }

    @Override
    public String getFuncao() {
        return "Responsável pelo laboratório";
    }
}