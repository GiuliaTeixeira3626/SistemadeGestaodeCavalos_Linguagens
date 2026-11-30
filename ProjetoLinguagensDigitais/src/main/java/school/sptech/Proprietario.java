package school.sptech;

public class Proprietario {
    private Integer id;
    private String nome;
    private String cpf;
    private String telefone;

    public Proprietario() {
    }

    public Proprietario(Integer id, String nome, String cpf, String telefone) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public Proprietario(String nome, String cpf, String telefone) {
        this(null, nome, cpf, telefone);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return String.format("Proprietario [ID: %d, Nome: %s, CPF: %s, Telefone: %s]",
                id != null ? id : 0, nome, cpf, telefone);
    }
}
