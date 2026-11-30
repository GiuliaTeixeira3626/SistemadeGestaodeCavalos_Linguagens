package school.sptech;

public class Premiacao {
    private Integer id;
    private String nomeEvento;
    private Integer colocacao;
    private Double valorPremio;
    private Integer cavaloId;
    private Integer modalidadeId;

    public Premiacao() {
    }

    public Premiacao(Integer id, String nomeEvento, Integer colocacao, Double valorPremio, Integer cavaloId, Integer modalidadeId) {
        this.id = id;
        this.nomeEvento = nomeEvento;
        this.colocacao = colocacao;
        this.valorPremio = valorPremio;
        this.cavaloId = cavaloId;
        this.modalidadeId = modalidadeId;
    }

    public Premiacao(String nomeEvento, Integer colocacao, Double valorPremio, Integer cavaloId, Integer modalidadeId) {
        this(null, nomeEvento, colocacao, valorPremio, cavaloId, modalidadeId);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomeEvento() {
        return nomeEvento;
    }

    public void setNomeEvento(String nomeEvento) {
        this.nomeEvento = nomeEvento;
    }

    public Integer getColocacao() {
        return colocacao;
    }

    public void setColocacao(Integer colocacao) {
        this.colocacao = colocacao;
    }

    public Double getValorPremio() {
        return valorPremio;
    }

    public void setValorPremio(Double valorPremio) {
        this.valorPremio = valorPremio;
    }

    public Integer getCavaloId() {
        return cavaloId;
    }

    public void setCavaloId(Integer cavaloId) {
        this.cavaloId = cavaloId;
    }

    public Integer getModalidadeId() {
        return modalidadeId;
    }

    public void setModalidadeId(Integer modalidadeId) {
        this.modalidadeId = modalidadeId;
    }

    @Override
    public String toString() {
        return String.format("Premiacao [ID: %d, Evento: %s, Colocacao: %d lugar, Premio: R$ %.2f, Cavalo ID: %d, Modalidade ID: %d]",
                id != null ? id : 0, nomeEvento, colocacao != null ? colocacao : 0,
                valorPremio != null ? valorPremio : 0.0,
                cavaloId != null ? cavaloId : 0,
                modalidadeId != null ? modalidadeId : 0);
    }
}
