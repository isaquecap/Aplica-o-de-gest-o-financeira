package service;

import model.Fatura;

import java.util.List;

/**
 * Classe responsável por calcular estatísticas relacionadas a faturas e produtos.
 */
public class Estatistica {

    private List<Fatura> faturas;

    /**
     * Construtor da classe Estatistica.
     *
     * @param faturas Lista de faturas para cálculo das estatísticas.
     */
    public Estatistica(List<Fatura> faturas) {
        if (faturas == null || faturas.isEmpty()) {
            throw new IllegalArgumentException("A lista de faturas não pode ser nula ou vazia.");
        }
        this.faturas = faturas;
    }

    /**
     * Calcula o número total de faturas.
     *
     * @return Número de faturas.
     */
    public int calcularNumeroDeFaturas() {
        return faturas.size();
    }

    /**
     * Calcula o número total de produtos em todas as faturas.
     *
     * @return Número total de produtos.
     */
    public int calcularNumeroDeProdutos() {
        return faturas.stream()
                .mapToInt(fatura -> fatura.getProdutos().size())
                .sum();
    }

    /**
     * Calcula o valor total de todas as faturas sem IVA.
     *
     * @return Valor total sem IVA.
     */
    public double calcularValorTotalSemIVA() {
        return faturas.stream()
                .mapToDouble(Fatura::calcularValorTotalSemIVA)
                .sum();
    }

    /**
     * Calcula o valor total do IVA em todas as faturas.
     *
     * @return Valor total do IVA.
     */
    public double calcularValorTotalDoIVA() {
        return faturas.stream()
                .mapToDouble(fatura -> fatura.calcularValorTotalComIVA() - fatura.calcularValorTotalSemIVA())
                .sum();
    }

    /**
     * Calcula o valor total de todas as faturas com IVA.
     *
     * @return Valor total com IVA.
     */
    public double calcularValorTotalComIVA() {
        return faturas.stream()
                .mapToDouble(Fatura::calcularValorTotalComIVA)
                .sum();
    }

    /**
     * Exibe as estatísticas calculadas.
     */
    public void exibirEstatisticas() {
        System.out.println("\n--- Estatísticas ---");
        System.out.println("Número de faturas: " + calcularNumeroDeFaturas());
        System.out.println("Número de produtos: " + calcularNumeroDeProdutos());
        System.out.println("Valor total sem IVA: " + calcularValorTotalSemIVA());
        System.out.println("Valor total do IVA: " + calcularValorTotalDoIVA());
        System.out.println("Valor total com IVA: " + calcularValorTotalComIVA());
    }
}
