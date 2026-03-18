package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Representa uma fatura associada a um cliente, contendo produtos e cálculos
 * financeiros.
 */
public class Fatura implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Número único da fatura. */
    private String numero;

    /** Cliente associado à fatura. */
    private Cliente cliente;

    /** Data de emissão da fatura. */
    private Date data;

    /** Lista de produtos associados à fatura. */
    private List<Produto> produtos;

    /**
     * Construtor da classe Fatura.
     *
     * @param numero  Número único da fatura.
     * @param cliente Cliente associado à fatura.
     * @param data    Data de emissão da fatura.
     * @throws IllegalArgumentException Se o número, cliente ou data forem
     *                                  inválidos.
     */
    public Fatura(String numero, Cliente cliente, Date data) {
        if (numero == null || numero.isEmpty()) {
            throw new IllegalArgumentException("O número da fatura não pode ser vazio.");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("O cliente associado à fatura não pode ser nulo.");
        }
        if (data == null) {
            throw new IllegalArgumentException("A data da fatura não pode ser nula.");
        }
        this.numero = numero;
        this.cliente = cliente;
        this.data = data;
        this.produtos = new ArrayList<>();
    }

    /**
     * Retorna o número da fatura.
     *
     * @return Número da fatura.
     */
    public String getNumero() {
        return numero;
    }

    /**
     * Define o número da fatura.
     *
     * @param numero Novo número da fatura. Não pode ser nulo ou vazio.
     */
    public void setNumero(String numero) {
        if (numero == null || numero.isEmpty()) {
            throw new IllegalArgumentException("O número da fatura não pode ser vazio.");
        }
        this.numero = numero;
    }

    /**
     * Retorna o cliente associado à fatura.
     *
     * @return Cliente da fatura.
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Retorna a data de emissão da fatura.
     *
     * @return Data da fatura.
     */
    public Date getData() {
        return new Date(data.getTime()); // Retorno defensivo
    }

    /**
     * Define a data de emissão da fatura.
     *
     * @param data Nova data da fatura. Não pode ser nula.
     * @throws IllegalArgumentException Se a data for nula.
     */
    public void setData(Date data) {
        if (data == null) {
            throw new IllegalArgumentException("A data da fatura não pode ser nula.");
        }
        this.data = data;
    }

    /**
     * Retorna a lista de produtos associados à fatura.
     *
     * @return Lista de produtos.
     */
    public List<Produto> getProdutos() {
        return new ArrayList<>(produtos); // Retorno defensivo
    }

    /**
     * Adiciona um produto à lista de produtos da fatura.
     *
     * @param produto Produto a ser adicionado. Não pode ser nulo.
     * @throws IllegalArgumentException Se o produto for nulo.
     */
    public void adicionarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto não pode ser nulo.");
        }
        this.produtos.add(produto);
    }

    /**
     * Calcula o valor total da fatura sem IVA.
     *
     * @return Valor total sem IVA.
     */
    public double calcularValorTotalSemIVA() {
        return produtos.stream()
                .mapToDouble(Produto::calcularValorTotalSemIVA)
                .sum();
    }

    /**
     * Calcula o valor total do IVA de todos os produtos na fatura.
     *
     * @return Valor total do IVA.
     */
    public double calcularValorTotalDoIVA() {
        return produtos.stream()
                .mapToDouble(produto -> produto.calcularIVA(cliente.getLocalizacao()))
                .sum();
    }

    /**
     * Calcula o valor total da fatura com IVA.
     *
     * @return Valor total com IVA.
     */
    public double calcularValorTotalComIVA() {
        return calcularValorTotalSemIVA() + calcularValorTotalDoIVA();
    }

    /**
     * Representação textual da fatura.
     *
     * @return String representando a fatura com informações detalhadas.
     */
    @Override
    public String toString() {
        return "Fatura{" +
                "numero='" + numero + '\'' +
                ", cliente=" + cliente +
                ", data=" + data +
                ", produtos=" + produtos +
                ", totalSemIVA=" + calcularValorTotalSemIVA() +
                ", totalComIVA=" + calcularValorTotalComIVA() +
                '}';
    }
}
