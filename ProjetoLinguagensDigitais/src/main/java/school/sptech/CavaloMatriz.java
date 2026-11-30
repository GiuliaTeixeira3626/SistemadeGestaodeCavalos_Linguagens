package school.sptech;

public class CavaloMatriz extends Cavalo {
    private String paiCampeao;
    private String maeCampea;
    private Double taxaCobertura;

    public CavaloMatriz() {
        super();
    }

    public CavaloMatriz(Integer id, String nome, String raca, Integer idade, Double valorBase,
                        Integer proprietarioId, String paiCampeao, String maeCampea, Double taxaCobertura) {
        super(id, nome, raca, idade, valorBase, proprietarioId);
        this.paiCampeao = paiCampeao;
        this.maeCampea = maeCampea;
        this.taxaCobertura = taxaCobertura;
    }

    public CavaloMatriz(String nome, String raca, Integer idade, Double valorBase,
                        Integer proprietarioId, String paiCampeao, String maeCampea, Double taxaCobertura) {
        this(null, nome, raca, idade, valorBase, proprietarioId, paiCampeao, maeCampea, taxaCobertura);
    }

    public String getPaiCampeao() {
        return paiCampeao;
    }

    public void setPaiCampeao(String paiCampeao) {
        this.paiCampeao = paiCampeao;
    }

    public String getMaeCampea() {
        return maeCampea;
    }

    public void setMaeCampea(String maeCampea) {
        this.maeCampea = maeCampea;
    }

    public Double getTaxaCobertura() {
        return taxaCobertura;
    }

    public void setTaxaCobertura(Double taxaCobertura) {
        this.taxaCobertura = taxaCobertura;
    }

    @Override
    public String getTipo() {
        return "MATRIZ_CAMPEAO";
    }

    @Override
    public Double calcularValor() {
        Double base = super.calcularValor();
        Double adicional = taxaCobertura != null ? taxaCobertura * 3.0 : 0.0;
        return base + adicional;
    }

    @Override
    public String toString() {
        return String.format(
                "CavaloMatriz [ID: %d, Nome: %s, Raca: %s, Idade: %d, Pai: %s, Mae: %s, Taxa Cobertura: R$ %.2f, Valor Total: R$ %.2f]",
                id != null ? id : 0, nome, raca, idade != null ? idade : 0,
                paiCampeao != null ? paiCampeao : "-",
                maeCampea != null ? maeCampea : "-",
                taxaCobertura != null ? taxaCobertura : 0.0,
                calcularValor()
        );
    }
}
