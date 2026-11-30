package school.sptech;

public class Cavalo {
    protected Integer id;
    protected String nome;
    protected String raca;
    protected Integer idade;
    protected Double valorBase;
    protected Integer proprietarioId;

    public Cavalo() {
    }

    public Cavalo(Integer id, String nome, String raca, Integer idade, Double valorBase, Integer proprietarioId) {
        this.id = id;
        this.nome = nome;
        this.raca = raca;
        this.idade = idade;
        this.valorBase = valorBase;
        this.proprietarioId = proprietarioId;
    }

    public Cavalo(String nome, String raca, Integer idade, Double valorBase, Integer proprietarioId) {
        this(null, nome, raca, idade, valorBase, proprietarioId);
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

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public Double getValorBase() {
        return valorBase;
    }

    public void setValorBase(Double valorBase) {
        this.valorBase = valorBase;
    }

    public Integer getProprietarioId() {
        return proprietarioId;
    }

    public void setProprietarioId(Integer proprietarioId) {
        this.proprietarioId = proprietarioId;
    }

    public String getTipo() {
        return "PADRAO";
    }

    public Double calcularValor() {
        return valorBase != null ? valorBase : 0.0;
    }

    @Override
    public String toString() {
        return String.format("Cavalo [ID: %d, Nome: %s, Raca: %s, Idade: %d, Valor: R$ %.2f, Proprietario ID: %d]",
                id != null ? id : 0, nome, raca, idade != null ? idade : 0,
                calcularValor(), proprietarioId != null ? proprietarioId : 0);
    }
}
