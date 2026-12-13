public class Solicitante extends Usuario {

    public Solicitante(String nome, String matricula, String email, boolean ativo) {
        super(nome, matricula, email, ativo);
    }

    @Override
    public String getFuncao() {
        return "Solicitante";
    }
}