package service;

import model.Fatura;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por gerenciar as faturas em um sistema.
 * Permite adicionar, listar e acessar faturas cadastradas.
 */
public class GerenciadorDeFaturas {

    /** Lista que armazena as faturas cadastradas. */
    private List<Fatura> faturas;

    /**
     * Construtor da classe GerenciadorDeFaturas.
     * Inicializa a lista de faturas como uma lista vazia.
     */
    public GerenciadorDeFaturas() {
        this.faturas = new ArrayList<>();
    }

    /**
     * Adiciona uma nova fatura à lista de faturas.
     * Verifica se já existe uma fatura com o mesmo número antes de adicionar.
     * 
     * @param fatura Fatura a ser adicionada.
     * @throws IllegalArgumentException Se a fatura for nula ou se já existir uma
     *                                  fatura com o mesmo número.
     */
    public void adicionarFatura(Fatura fatura) {
        if (fatura == null) {
            throw new IllegalArgumentException("Fatura não pode ser nula.");
        }
        if (faturas.stream().anyMatch(f -> f.getNumero().equals(fatura.getNumero()))) {
            throw new IllegalArgumentException("Já existe uma fatura com o mesmo número.");
        }
        faturas.add(fatura);
    }

    /**
     * Retorna a lista de faturas cadastradas.
     * 
     * @return Lista de faturas.
     */
    public List<Fatura> getFaturas() {
        return faturas;
    }

    /**
     * Lista todas as faturas cadastradas no console.
     * Exibe uma mensagem se nenhuma fatura estiver cadastrada.
     */
    public void listarFaturas() {
        if (faturas.isEmpty()) {
            System.out.println("Nenhuma fatura cadastrada.");
        } else {
            faturas.forEach(System.out::println);
        }
    }
}
