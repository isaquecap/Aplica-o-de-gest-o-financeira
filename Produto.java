package model;

import java.io.Serializable;

/**
 * Classe abstrata para representar um produto.
 * Contém atributos comuns para todos os tipos de produtos e métodos para
 * manipulação dos mesmos.
 */
public abstract class Produto implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Código único que identifica o produto. */
    private final String codigo;

    /** Nome do produto. */
    private String nome;

    /** Descrição detalhada do produto. */
    private String descricao;

    /** Quantidade disponível do produto. */
    private int quantidade;

    /** Valor unitário do produto, sem IVA. */
    private double valorUnitario;

    /** Tipo do produto (exemplo: Alimentar, Farmacêutico). */
    private final String tipoProduto;

    /**
     * Construtor da classe Produto.
     *
     * @param codigo        Código do produto.
     * @param nome          Nome do produto.
     * @param descricao     Descrição do produto.
     * @param quantidade    Quantidade do produto.
     * @param valorUnitario Valor unitário do produto.
     * @param tipoProduto   Tipo do produto (ex.: Alimentar, Farmacêutico).
     * @throws IllegalArgumentException Se qualquer parâmetro for inválido.
     */
    public Produto(String codigo, String nome, String descricao, int quantidade, double valorUnitario,
            String tipoProduto) {
        if (codigo == null || codigo.isEmpty()) {
            throw new IllegalArgumentException("O código do produto não pode ser vazio.");
        }
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("O nome do produto não pode ser vazio.");
        }
        if (descricao == null || descricao.isEmpty()) {
            throw new IllegalArgumentException("A descrição do produto não pode ser vazia.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        if (valorUnitario <= 0) {
            throw new IllegalArgumentException("O valor unitário deve ser maior que zero.");
        }
        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        this.tipoProduto = tipoProduto;
    }

    /**
     * Retorna o código do produto.
     *
     * @return Código do produto.
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Retorna o nome do produto.
     *
     * @return Nome do produto.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Retorna a descrição do produto.
     *
     * @return Descrição do produto.
     */
    public String getDescricao() {
        return descricao;
    }

    /**
     * Retorna a quantidade disponível do produto.
     *
     * @return Quantidade do produto.
     */
    public int getQuantidade() {
        return quantidade;
    }

    /**
     * Retorna o valor unitário do produto.
     *
     * @return Valor unitário do produto.
     */
    public double getValorUnitario() {
        return valorUnitario;
    }

    /**
     * Retorna o tipo do produto.
     *
     * @return Tipo do produto.
     */
    public String getTipoProduto() {
        return tipoProduto;
    }

    /**
     * Define o nome do produto.
     *
     * @param nome Nome do produto. Não pode ser nulo ou vazio.
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Define a descrição do produto.
     *
     * @param descricao Descrição do produto. Não pode ser nula ou vazia.
     */
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    /**
     * Define a quantidade disponível do produto.
     *
     * @param quantidade Quantidade do produto. Deve ser maior que zero.
     */
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    /**
     * Define o valor unitário do produto.
     *
     * @param valorUnitario Valor unitário do produto. Deve ser maior que zero.
     */
    public void setValorUnitario(double valorUnitario) {
        this.valorUnitario = valorUnitario;
    }

    /**
     * Calcula o valor total do produto sem incluir o IVA.
     *
     * @return Valor total sem IVA (quantidade * valor unitário).
     */
    public double calcularValorTotalSemIVA() {
        return quantidade * valorUnitario;
    }

    /**
     * Método abstrato para calcular o IVA com base na localização.
     *
     * @param localizacao Localização do cliente (ex.: Continente, Madeira, Açores).
     * @return Valor do IVA calculado.
     */
    public abstract double calcularIVA(String localizacao);

    /**
     * Retorna uma representação textual do produto.
     *
     * @return Representação textual com os atributos do produto.
     */
    @Override
    public String toString() {
        return "Produto{" +
                "codigo='" + codigo + '\'' +
                ", nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", quantidade=" + quantidade +
                ", valorUnitario=" + valorUnitario +
                '}';
    }
}
