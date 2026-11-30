package school.sptech;

public class Modalidade {
    private Integer id;
    private String nome;
    private String categoria;

    public Modalidade() {
    }

    public Modalidade(Integer id, String nome, String categoria) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
    }

    public Modalidade(String nome, String categoria) {
        this(null, nome, categoria);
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

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return String.format("Modalidade [ID: %d, Nome: %s, Categoria: %s]",
                id != null ? id : 0, nome, categoria);
    }
}
