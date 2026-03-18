package service;

import model.Cliente;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por gerenciar os clientes em um sistema.
 * Permite adicionar, listar, editar e buscar clientes cadastrados.
 */
public class GerenciadorDeClientes {

    /** Lista que armazena os clientes cadastrados. */
    private List<Cliente> clientes;

    /**
     * Construtor da classe GerenciadorDeClientes.
     * Inicializa a lista de clientes como uma lista vazia.
     */
    public GerenciadorDeClientes() {
        this.clientes = new ArrayList<>();
    }

    /**
     * Adiciona um novo cliente à lista.
     * Verifica se o cliente já existe com o mesmo NIF antes de adicionar.
     * 
     * @param cliente Cliente a ser adicionado.
     * @throws IllegalArgumentException Se o cliente for nulo ou se já existir outro
     *                                  cliente com o mesmo NIF.
     */
    public void adicionarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo.");
        }
        if (clientes.stream().anyMatch(c -> c.getNIF().equals(cliente.getNIF()))) {
            throw new IllegalArgumentException("Já existe um cliente com o mesmo NIF.");
        }
        clientes.add(cliente);
    }

    /**
     * Retorna a lista de clientes cadastrados.
     * 
     * @return Lista de clientes.
     */
    public List<Cliente> getClientes() {
        return clientes;
    }

    /**
     * Lista todos os clientes cadastrados no console.
     * Exibe uma mensagem se nenhum cliente estiver cadastrado.
     */
    public void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            clientes.forEach(System.out::println);
        }
    }

    /**
     * Edita os dados de um cliente existente na lista.
     * Permite alterar o nome e a localização de um cliente pelo seu NIF.
     * 
     * @param nif             NIF do cliente a ser editado.
     * @param novoNome        Novo nome do cliente.
     * @param novaLocalizacao Nova localização do cliente.
     * @throws IllegalArgumentException Se o cliente não for encontrado.
     */
    public void editarCliente(String nif, String novoNome, String novaLocalizacao) {
        Cliente cliente = buscarCliente(nif);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não encontrado.");
        }
        cliente.setNome(novoNome);
        cliente.setLocalizacao(novaLocalizacao);
    }

    /**
     * Busca um cliente na lista pelo seu NIF.
     * 
     * @param nif NIF do cliente a ser buscado.
     * @return Cliente correspondente ao NIF, ou {@code null} se não for encontrado.
     */
    public Cliente buscarCliente(String nif) {
        return clientes.stream()
                .filter(cliente -> cliente.getNIF().equals(nif))
                .findFirst()
                .orElse(null);
    }
}