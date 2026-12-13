public abstract class Usuario {

    private String nome;
    private String matricula;
    private String email;
    private boolean ativo;

    public Usuario(String nome, String matricula, String email, boolean ativo) {
        this.nome = nome;
        this.matricula = matricula;
        this.email = email;
        this.ativo = ativo;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getEmail() {
        return email;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public abstract String getFuncao();
}