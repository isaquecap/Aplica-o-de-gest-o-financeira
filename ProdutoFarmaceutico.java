package model;

/**
 * Representa um produto farmacêutico.
 * Esta classe estende a classe abstrata {@link Produto} e adiciona
 * características específicas de produtos farmacêuticos, como a necessidade
 * de prescrição médica, a categoria e o médico responsável.
 */
public class ProdutoFarmaceutico extends Produto {
    private static final long serialVersionUID = 1L;

    /** Indica se o produto exige prescrição médica. */
    private boolean prescricao;

    /** Categoria do produto farmacêutico (ex.: animais, humanos, etc.). */
    private String categoria;

    /** Nome do médico responsável pela prescrição do produto. */
    private String medico;

    /**
     * Construtor da classe ProdutoFarmaceutico.
     *
     * @param codigo        Código único do produto.
     * @param nomeProduto   Nome do produto.
     * @param descricao     Descrição detalhada do produto.
     * @param quantidade    Quantidade disponível do produto.
     * @param valorUnitario Valor unitário do produto.
     * @param prescricao    Indica se o produto exige prescrição médica.
     * @param categoria     Categoria do produto farmacêutico (ex.: animais,
     *                      humanos, etc.).
     * @param medico        Nome do médico responsável pela prescrição médica.
     */
    public ProdutoFarmaceutico(String codigo, String nomeProduto, String descricao, int quantidade,
            double valorUnitario,
            boolean prescricao, String categoria, String medico) {
        super(codigo, nomeProduto, descricao, quantidade, valorUnitario, "Farmaceutico");
        this.prescricao = prescricao;
        this.categoria = (categoria != null) ? categoria : "indefinida"; // Categoria padrão
        this.medico = (medico != null) ? medico : "indefinido"; // Médico padrão
    }

    /**
     * Calcula o valor total do IVA do produto farmacêutico com base na localização
     * e em regras adicionais.
     *
     * Regras adicionais:
     * <ul>
     * <li>Produtos que exigem prescrição médica têm IVA reduzido.</li>
     * <li>Produtos da categoria "animais" que não exigem prescrição têm 1% de
     * redução na taxa de IVA.</li>
     * </ul>
     *
     * @param localizacao Localização do cliente (Continente, Madeira, Açores).
     * @return Valor total do IVA calculado.
     */
    @Override
    public double calcularIVA(String localizacao) {
        double taxaBase = prescricao ? (localizacao.equalsIgnoreCase("Continente") ? 0.06
                : (localizacao.equalsIgnoreCase("Madeira") ? 0.05 : 0.04)) : 0.23;

        // Regra adicional para produtos da categoria "animais"
        if (categoria != null && categoria.equalsIgnoreCase("animais") && !prescricao) {
            taxaBase -= 0.01;
        }

        return calcularValorTotalSemIVA() * taxaBase;
    }

    /**
     * Calcula a taxa de IVA aplicável ao produto farmacêutico com base na
     * localização
     * e em regras adicionais.
     *
     * Regras adicionais:
     * <ul>
     * <li>Produtos que exigem prescrição médica têm IVA reduzido.</li>
     * <li>Produtos da categoria "animais" que não exigem prescrição têm 1% de
     * redução na taxa de IVA.</li>
     * </ul>
     *
     * @param localizacao Localização do cliente (Continente, Madeira, Açores).
     * @return Taxa de IVA aplicável.
     */
    public double calcularTaxaIVA(String localizacao) {
        double taxaBase = prescricao ? (localizacao.equalsIgnoreCase("Continente") ? 0.06
                : (localizacao.equalsIgnoreCase("Madeira") ? 0.05 : 0.04)) : 0.23;

        // Regra adicional para produtos da categoria "animais"
        if (categoria != null && categoria.equalsIgnoreCase("animais") && !prescricao) {
            taxaBase -= 0.01;
        }

        return taxaBase;
    }

    /**
     * Retorna se o produto exige prescrição médica.
     *
     * @return {@code true} se o produto exigir prescrição, {@code false} caso
     *         contrário.
     */
    public boolean isPrescricao() {
        return prescricao;
    }

    /**
     * Define se o produto exige prescrição médica.
     *
     * @param prescricao {@code true} para exigir prescrição, {@code false} caso
     *                   contrário.
     */
    public void setPrescricao(boolean prescricao) {
        this.prescricao = prescricao;
    }

    /**
     * Retorna a categoria do produto farmacêutico.
     *
     * @return Categoria do produto (ex.: animais, humanos, etc.).
     */
    public String getCategoria() {
        return categoria;
    }

    /**
     * Define a categoria do produto farmacêutico.
     *
     * @param categoria Categoria do produto (ex.: animais, humanos, etc.).
     */
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    /**
     * Retorna o nome do médico responsável pela prescrição.
     *
     * @return Nome do médico responsável.
     */
    public String getMedico() {
        return medico;
    }

    /**
     * Define o nome do médico responsável pela prescrição.
     *
     * @param medico Nome do médico responsável.
     */
    public void setMedico(String medico) {
        this.medico = medico;
    }

    /**
     * Retorna uma representação textual do produto farmacêutico.
     *
     * @return Representação textual com os atributos do produto farmacêutico.
     */
    @Override
    public String toString() {
        return super.toString() + ", prescricao=" + prescricao + ", categoria='" + categoria + "', medico='" + medico
                + "'";
    }
}
