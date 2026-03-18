package service;

import model.Cliente;
import model.Fatura;
import model.Produto;
import model.ProdutoAlimentar;
import model.ProdutoFarmaceutico;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Classe responsável pela persistência de dados (clientes e faturas).
 */
public class Persistencia {

    /**
     * Salva a lista de clientes em um arquivo binário.
     *
     * @param clientes Lista de clientes.
     * @param arquivo  Nome do arquivo onde os dados serão salvos.
     * @throws IOException Se ocorrer um erro ao salvar.
     */
    public void salvarClientes(List<Cliente> clientes, String arquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(clientes);
        }
    }

    /**
     * Carrega a lista de clientes de um arquivo binário.
     *
     * @param arquivo Nome do arquivo onde os dados estão salvos.
     * @return Lista de clientes carregada.
     * @throws IOException            Se ocorrer um erro ao carregar.
     * @throws ClassNotFoundException Se a classe dos objetos salvos não for
     *                                encontrada.
     */
    @SuppressWarnings("unchecked")
    public List<Cliente> carregarClientes(String arquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (List<Cliente>) ois.readObject();
        }
    }

    /**
     * Salva a lista de faturas em um arquivo binário.
     *
     * @param faturas Lista de faturas.
     * @param arquivo Nome do arquivo onde os dados serão salvos.
     * @throws IOException Se ocorrer um erro ao salvar.
     */
    public void salvarFaturas(List<Fatura> faturas, String arquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(faturas);
        }
    }

        /**
     * Exporta faturas para um arquivo de texto.
     *
     * @param faturas Lista de faturas.
     * @param arquivo Nome do arquivo onde os dados serão exportados.
     * @throws IOException Se ocorrer um erro ao salvar.
     */
    public void salvarFaturasComoTexto(List<Fatura> faturas, String arquivo) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo))) {
            for (Fatura fatura : faturas) {
                // Informações básicas da fatura
                bw.write(fatura.getNumero() + "|" + fatura.getCliente().getNome() + "|" + fatura.getCliente().getNIF() + "|" + fatura.getCliente().getLocalizacao() + "|" + new SimpleDateFormat("yyyy-MM-dd").format(fatura.getData()));
                bw.newLine();
    
                // Exportar detalhes de cada produto
                for (Produto produto : fatura.getProdutos()) {
                    double totalSemIVA = produto.calcularValorTotalSemIVA();
                    double iva = produto.calcularIVA(fatura.getCliente().getLocalizacao());
                    double totalComIVA = totalSemIVA + iva;
    
                    // Informações adicionais para produtos alimentares
                    if (produto.getTipoProduto() == "Alimentar") {
                        ProdutoAlimentar pa = (ProdutoAlimentar) produto;
                        double taxaBase = pa.calcularTaxaIVA(fatura.getCliente().getLocalizacao());
                        bw.write("PRODUTO|" + produto.getTipoProduto() + "|" + produto.getCodigo() + "|" + produto.getNome() + "|" + produto.getDescricao() + "|" + produto.getQuantidade() + "|" + produto.getValorUnitario() + "|" + totalSemIVA + "|" + taxaBase*100+"%" + "|" + iva + "|" + totalComIVA);
                        bw.write("|" + pa.isBiologico() + "|" + pa.getTipoTaxa() + "|" + (pa.getCertificacoes().isEmpty() ? "" : String.join(",", pa.getCertificacoes())) + "|" + pa.getCategoria());
                    }
                    // Informações adicionais para produtos farmacêuticos
                    else if (produto.getTipoProduto() == "Farmaceutico") {
                        ProdutoFarmaceutico pf = (ProdutoFarmaceutico) produto;
                        double taxaBase = pf.calcularTaxaIVA(fatura.getCliente().getLocalizacao());
                        bw.write("PRODUTO|" + produto.getTipoProduto() + "|" + produto.getCodigo() + "|" + produto.getNome() + "|" + produto.getDescricao() + "|" + produto.getQuantidade() + "|" + produto.getValorUnitario() + "|" + totalSemIVA + "|" + taxaBase*100+"%" + "|" + iva + "|" + totalComIVA);
                        bw.write("|" + pf.isPrescricao() + "|" + (pf.isPrescricao() ? pf.getMedico() : pf.getCategoria()));
                    }
                    bw.newLine();
                }
    
                // Exportar totais da fatura
                bw.write("TOTAIS|" + fatura.calcularValorTotalSemIVA() + "|" + fatura.calcularValorTotalDoIVA() + "|" + fatura.calcularValorTotalComIVA());
                bw.newLine();
            }
        }
    }
    

    /**
     * Carrega a lista de faturas de um arquivo binário.
     *
     * @param arquivo Nome do arquivo onde os dados estão salvos.
     * @return Lista de faturas carregada.
     * @throws IOException            Se ocorrer um erro ao carregar.
     * @throws ClassNotFoundException Se a classe dos objetos salvos não for
     *                                encontrada.
     */
    @SuppressWarnings("unchecked")
    public List<Fatura> carregarFaturas(String arquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (List<Fatura>) ois.readObject();
        }
    }

    /**
     * Importa faturas de um arquivo de texto.
     *
     * @param arquivo Nome do arquivo de onde os dados serão importados.
     * @param clientes lista de clientes
     * @return Lista de faturas importadas.
     * @throws IOException Se ocorrer um erro ao carregar.
     */
    public List<Fatura> importarFaturas(String arquivo, List<Cliente> clientes) throws IOException {
        List<Fatura> faturas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            Fatura faturaAtual = null;
    
            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue; // Ignorar linhas em branco
                }
    
                String[] partes = linha.split("\\|");
                if (partes[0].equals("TOTAIS")) {
                    // Informações de totais são apenas informativas, podem ser ignoradas na reconstrução
                    continue;
                } else if (!partes[0].equals("PRODUTO")) {
                    // Criar uma nova fatura
                    String numero = partes[0];
                    String clienteNome = partes[1];
                    String clienteNIF = partes[2];
                    String localizacao = partes[3];
                    Date data = new SimpleDateFormat("yyyy-MM-dd").parse(partes[4]);
    
                    Cliente cliente = clientes.stream()
                            .filter(c -> c.getNIF().equals(clienteNIF))
                            .findFirst()
                            .orElse(new Cliente(clienteNome, clienteNIF, localizacao));
    
                    faturaAtual = new Fatura(numero, cliente, data);
                    faturas.add(faturaAtual);
                } else {
                    // Recriar um produto
                    String tipoProduto = partes[1];
                    String codigo = partes[2];
                    String nome = partes[3];
                    String descricao = partes[4];
                    int quantidade = Integer.parseInt(partes[5]);
                    double valorUnitario = Double.parseDouble(partes[6]);
    
                    if (tipoProduto.equals("Alimentar")) {
                        boolean biologico = Boolean.parseBoolean(partes[11]);
                        String tipoTaxa = partes[12];
                        List<String> certificacoes = partes[13].isEmpty() ? List.of() : List.of(partes[13].split(","));
                        String categoria = partes[14];
    
                        ProdutoAlimentar pa = new ProdutoAlimentar(codigo, nome, descricao, quantidade, valorUnitario,
                                biologico, tipoTaxa, certificacoes, categoria);
                        faturaAtual.adicionarProduto(pa);
                    } else if (tipoProduto.equals("Farmaceutico")) {
                        boolean prescricao = Boolean.parseBoolean(partes[11]);
                        if (prescricao) {
                            String medico = partes[12];
                            ProdutoFarmaceutico pf = new ProdutoFarmaceutico(codigo, nome, descricao, quantidade,
                                    valorUnitario, true, null, medico);
                            faturaAtual.adicionarProduto(pf);
                        } else {
                            String categoria = partes[12];
                            ProdutoFarmaceutico pf = new ProdutoFarmaceutico(codigo, nome, descricao, quantidade,
                                    valorUnitario, false, categoria, null);
                            faturaAtual.adicionarProduto(pf);
                        }
                    }
                }
            }
        } catch (ParseException e) {
            throw new IOException("Erro ao interpretar a data no arquivo.", e);
        }
        return faturas;
    }
    
}
