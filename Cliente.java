package model;

import java.io.Serializable;

/**
 * Representa um cliente com informações básicas como nome, NIF e localização.
 * Classe projetada para encapsular os dados do cliente e oferecer métodos para acessá-los
 * e modificá-los de forma controlada.
 * 
 * Segue os princípios de programação orientada a objetos.
 */
public class Cliente implements Serializable {
    // Versão da serialização (recomendada para manter compatibilidade)
    private static final long serialVersionUID = 1L;

    /** Nome do cliente */
    private String nome;

    /** Número de Identificação Fiscal (NIF) do cliente */
    private String nif;

    /** Localização do cliente (Continente, Madeira ou Açores) */
    private String localizacao;

    /**
     * Construtor que inicializa os atributos do cliente.
     * 
     * @param nome Nome do cliente.
     * @param nif Número de Identificação Fiscal do cliente. Deve ter 9 dígitos.
     * @param localizacao Localização do cliente. Deve ser "Continente", "Madeira" ou "Açores".
     * @throws IllegalArgumentException Se algum parâmetro for inválido.
     */
    public Cliente(String nome, String nif, String localizacao) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        if (nif == null || nif.length() != 9 || !nif.matches("\\d+")) {
            throw new IllegalArgumentException("O NIF deve ter exatamente 9 dígitos.");
        }
        if (!localizacao.equalsIgnoreCase("Continente") &&
            !localizacao.equalsIgnoreCase("Madeira") &&
            !localizacao.equalsIgnoreCase("Acores")) {
            throw new IllegalArgumentException("A localização deve ser 'Continente', 'Madeira' ou 'Acores'.");
        }
        this.nome = nome;
        this.nif = nif;
        this.localizacao = localizacao;
    }

    /**
     * Retorna o nome do cliente.
     * 
     * @return Nome do cliente.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Define um novo nome para o cliente.
     * 
     * @param nome Novo nome do cliente.
     * @throws IllegalArgumentException Se o nome for nulo ou vazio.
     */
    public void setNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        this.nome = nome;
    }

    /**
     * Retorna o NIF do cliente.
     * 
     * @return NIF do cliente.
     */
    public String getNIF() {
        return nif;
    }

    /**
     * Define um novo NIF para o cliente.
     * 
     * @param nif Novo NIF do cliente. Deve ter 9 dígitos.
     * @throws IllegalArgumentException Se o NIF for inválido.
     */
    public void setNIF(String nif) {
        if (nif == null || nif.length() != 9 || !nif.matches("\\d+")) {
            throw new IllegalArgumentException("O NIF deve ter exatamente 9 dígitos.");
        }
        this.nif = nif;
    }

    /**
     * Retorna a localização do cliente.
     * 
     * @return Localização do cliente.
     */
    public String getLocalizacao() {
        return localizacao;
    }

    /**
     * Define uma nova localização para o cliente.
     * 
     * @param localizacao Nova localização do cliente. Deve ser "Continente", "Madeira" ou "Açores".
     * @throws IllegalArgumentException Se a localização for inválida.
     */
    public void setLocalizacao(String localizacao) {
        if (!localizacao.equalsIgnoreCase("Continente") &&
            !localizacao.equalsIgnoreCase("Madeira") &&
            !localizacao.equalsIgnoreCase("Acores")) {
            throw new IllegalArgumentException("A localização deve ser 'Continente', 'Madeira' ou 'Açores'.");
        }
        this.localizacao = localizacao;
    }

    /**
     * Representação textual do cliente.
     * 
     * @return String representando o cliente.
     */
    @Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nome + '\'' +
                ", nif='" + nif + '\'' +
                ", localizacao='" + localizacao + '\'' +
                '}';
    }
}
