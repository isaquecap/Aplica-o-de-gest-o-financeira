
import model.Cliente;
import model.Fatura;
import model.Produto;
import model.ProdutoAlimentar;
import model.ProdutoFarmaceutico;
import service.GerenciadorDeClientes;
import service.GerenciadorDeFaturas;
import service.Persistencia;
import service.Estatistica;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

/**
 * Classe principal para gerenciar o sistema de faturas e clientes.
 * 
 * Este programa permite:
 * - Gerenciar clientes (adicionar, listar e editar).
 * - Gerenciar faturas (criar, listar, editar e visualizar).
 * - Exibir estatísticas relacionadas às faturas.
 * - Salvar e carregar dados de clientes e faturas.
 * - Exportar e importar faturas em formato de texto.
 * 
 * O método `main` é o ponto de entrada do sistema e utiliza menus interativos
 * para
 * que o usuário selecione as operações desejadas.
 */
public class Main {

    /**
     * Método principal que inicia a execução do programa.
     * 
     * @param args Argumentos da linha de comando (não utilizados neste programa).
     */
    public static void main(String[] args) {
        GerenciadorDeClientes gerenciadorDeClientes = new GerenciadorDeClientes();
        GerenciadorDeFaturas gerenciadorDeFaturas = new GerenciadorDeFaturas();
        Persistencia persistencia = new Persistencia();
        Scanner scanner = new Scanner(System.in);
        boolean success = false;

        while (!success) {
            try {
                // Exibe o menu principal e processa a opção escolhida
                int opcao = menuPrincipal(scanner);

                switch (opcao) {
                    case 1 -> gerenciarClientes(gerenciadorDeClientes, scanner);
                    case 2 -> gerenciarFaturas(gerenciadorDeClientes, gerenciadorDeFaturas, scanner);
                    case 3 -> exibirEstatisticas(gerenciadorDeFaturas);
                    case 4 -> salvarDados(gerenciadorDeClientes, gerenciadorDeFaturas, persistencia);
                    case 5 -> carregarDados(gerenciadorDeClientes, gerenciadorDeFaturas, persistencia);
                    case 6 -> salvarFaturasComoTexto(gerenciadorDeFaturas, persistencia);
                    case 7 -> importarFaturasComoTexto(gerenciadorDeFaturas, gerenciadorDeClientes, persistencia);
                    case 8 -> {
                        System.out.println("Encerrando o programa...");
                        salvarDados(gerenciadorDeClientes, gerenciadorDeFaturas, persistencia);
                        System.out.println("Os dados foram salvos automaticamente com sucesso!");
                        scanner.close();
                        return;
                    }
                    default -> System.out.println("Opção inválida, tente novamente.");
                }
            } catch (Exception e) {
                System.out.println("Operação cancelada devido a um erro inesperado.");
                return;
            }
        }
    }

    private static int menuPrincipal(Scanner scanner) {
        System.out.println("\n--- POO Financial Services(POOFS) ---");
        System.out.println("1. Gerenciar Clientes");
        System.out.println("2. Gerenciar Faturas");
        System.out.println("3. Estatísticas");
        System.out.println("4. Salvar Dados");
        System.out.println("5. Carregar Dados");
        System.out.println("6. Exportar Fatura");
        System.out.println("7. importar Fatura");
        System.out.println("8. Sair");
        System.out.print("Escolha uma opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine(); // Consumir quebra de linha
        return opcao;
    }

    private static void gerenciarClientes(GerenciadorDeClientes gerenciadorDeClientes, Scanner scanner) {
        while (true) {
            int opcao = menuClientes(scanner);

            switch (opcao) {
                case 1 -> {
                    System.out.print("Nome do Cliente: ");
                    String nome = scanner.nextLine();
                    System.out.print("NIF do Cliente: ");
                    String nif = scanner.nextLine();
                    System.out.print("Localização (Continente, Madeira, Açores): ");
                    String localizacao = scanner.nextLine();

                    try {
                        Cliente cliente = new Cliente(nome, nif, localizacao);
                        gerenciadorDeClientes.adicionarCliente(cliente);
                        System.out.println("Cliente adicionado com sucesso!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                }
                case 2 -> gerenciadorDeClientes.listarClientes();
                case 3 -> {
                    System.out.print("NIF do Cliente a editar: ");
                    String nif = scanner.nextLine();
                    System.out.print("Novo Nome: ");
                    String novoNome = scanner.nextLine();
                    System.out.print("Nova Localização: ");
                    String novaLocalizacao = scanner.nextLine();

                    try {
                        gerenciadorDeClientes.editarCliente(nif, novoNome, novaLocalizacao);
                        System.out.println("Cliente editado com sucesso!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                }
                case 4 -> {
                    return;
                }
                default -> System.out.println("Opção inválida, tente novamente.");
            }
        }
    }

    private static int menuClientes(Scanner scanner) {
        System.out.println("\n--- Gerenciamento de Clientes ---");
        System.out.println("1. Adicionar Cliente");
        System.out.println("2. Listar Clientes");
        System.out.println("3. Editar Cliente");
        System.out.println("4. Voltar");
        System.out.print("Escolha uma opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();
        return opcao;
    }

    private static void gerenciarFaturas(GerenciadorDeClientes gerenciadorDeClientes,
            GerenciadorDeFaturas gerenciadorDeFaturas, Scanner scanner) {
        while (true) {
            int opcao = menuFaturas(scanner);

            switch (opcao) {
                case 1 -> {
                    System.out.print("NIF do Cliente: ");
                    String nifCliente = scanner.nextLine();
                    Cliente cliente = gerenciadorDeClientes.buscarCliente(nifCliente);
                    if (cliente == null) {
                        System.out.println("Cliente não encontrado!");
                        break;
                    }

                    // Exibe informações do cliente
                    System.out.println("\n--- Dados do Cliente ---");
                    System.out.println("Nome: " + cliente.getNome());
                    System.out.println("NIF: " + cliente.getNIF());
                    System.out.println("Localização: " + cliente.getLocalizacao());

                    System.out.print("Número da Fatura: ");
                    String numeroFatura = scanner.nextLine();
                    System.out.print("Data da Fatura (dd/MM/yyyy): ");
                    String dataFatura = scanner.nextLine();

                    try {
                        Date data = new SimpleDateFormat("dd/MM/yyyy").parse(dataFatura);
                        // Vincula automaticamente o cliente à fatura
                        Fatura fatura = new Fatura(numeroFatura, cliente, data);

                        System.out.print("Quantos produtos deseja adicionar? ");
                        int qtdProdutos = scanner.nextInt();
                        scanner.nextLine();
                        for (int i = 0; i < qtdProdutos; i++) {
                            System.out.print("Tipo de Produto (1-Alimentar, 2-Farmacêutico): ");
                            int tipoProduto = scanner.nextInt();
                            scanner.nextLine();
                            System.out.print("Código do Produto: ");
                            String codigo = scanner.nextLine();
                            System.out.print("Nome do Produto: ");
                            String nomeProduto = scanner.nextLine();
                            System.out.print("Descrição do Produto: ");
                            String descricao = scanner.nextLine();
                            System.out.print("Quantidade: ");
                            int quantidade = scanner.nextInt();
                            System.out.print("Valor Unitário: ");
                            double valorUnitario = scanner.nextDouble();
                            scanner.nextLine();

                            if (tipoProduto == 1) {
                                System.out.print("Tipo de Taxa (reduzida, intermediaria, normal): ");
                                String tipoTaxa = scanner.nextLine();

                                List<String> certificacoes = List.of(); // Certificações por padrão vazias
                                String categoria = ""; // Categoria por padrão vazia

                                if (tipoTaxa.equalsIgnoreCase("reduzida")) {
                                    System.out.println("Informe as certificações (máximo 4, separadas por vírgula): ");
                                    String certInput = scanner.nextLine();
                                    certificacoes = List.of(certInput.split(","));
                                    if (certificacoes.size() > 4) {
                                        System.out.println(
                                                "O produto não pode ter mais de 4 certificações. Ajuste o número.");
                                        break;
                                    }
                                } else if (tipoTaxa.equalsIgnoreCase("intermediaria")) {
                                    System.out.print("Informe a categoria (congelados, enlatados, vinho): ");
                                    categoria = scanner.nextLine();
                                    if (!categoria.equalsIgnoreCase("congelados") &&
                                            !categoria.equalsIgnoreCase("enlatados") &&
                                            !categoria.equalsIgnoreCase("vinho")) {
                                        System.out.println("Categoria inválida para a taxa intermédia.");
                                        break;
                                    }
                                }

                                System.out.print("É biológico? (true/false): ");
                                boolean biologico = scanner.nextBoolean();
                                scanner.nextLine();

                                ProdutoAlimentar produto = new ProdutoAlimentar(
                                        codigo, nomeProduto, descricao, quantidade, valorUnitario,
                                        biologico, tipoTaxa, certificacoes, categoria);
                                fatura.adicionarProduto(produto);

                            } else if (tipoProduto == 2) {
                                System.out.print("Requer prescrição? (true/false): ");
                                boolean prescricao = scanner.nextBoolean();
                                scanner.nextLine();

                                if (prescricao) {
                                    System.out.print("Nome do médico que prescreveu: ");
                                    String medico = scanner.nextLine();
                                    ProdutoFarmaceutico produto = new ProdutoFarmaceutico(
                                            codigo, nomeProduto, descricao, quantidade, valorUnitario, true, null,
                                            medico);
                                    fatura.adicionarProduto(produto);
                                } else {
                                    System.out.print("Categoria (beleza, bem-estar, bebés, animais, outro): ");
                                    String categoria = scanner.nextLine();
                                    ProdutoFarmaceutico produto = new ProdutoFarmaceutico(
                                            codigo, nomeProduto, descricao, quantidade, valorUnitario, false,
                                            categoria, null);
                                    fatura.adicionarProduto(produto);
                                }
                            }
                        }

                        gerenciadorDeFaturas.adicionarFatura(fatura);
                        System.out.println("Fatura criada com sucesso!");
                    } catch (ParseException e) {
                        System.out.println("Erro ao interpretar a data: " + e.getMessage());
                    }
                }

                case 2 -> gerenciadorDeFaturas.listarFaturas();

                case 3 -> {
                    System.out.print("Digite o número da fatura que deseja editar: ");
                    String numeroFatura = scanner.nextLine();

                    // Busca a fatura pelo número
                    Fatura fatura = gerenciadorDeFaturas.getFaturas().stream()
                            .filter(f -> f.getNumero().equals(numeroFatura))
                            .findFirst()
                            .orElse(null);

                    if (fatura == null) {
                        System.out.println("Fatura não encontrada.");
                        break;
                    }

                    while (true) {
                        int opcaoEdicao = menuEditarFaturas(scanner);

                        switch (opcaoEdicao) {
                            case 1 -> {
                                System.out.print("Novo número da fatura: ");
                                String novoNumero = scanner.nextLine();
                                fatura.setNumero(novoNumero);
                                System.out.println("Número da fatura atualizado com sucesso!");
                            }
                            case 2 -> {
                                System.out.print("Nova data da fatura (dd/MM/yyyy): ");
                                String novaData = scanner.nextLine();
                                try {
                                    Date data = new SimpleDateFormat("dd/MM/yyyy").parse(novaData);
                                    fatura.setData(data);
                                    System.out.println("Data da fatura atualizada com sucesso!");
                                } catch (ParseException e) {
                                    System.out.println("Erro ao interpretar a data: " + e.getMessage());
                                }
                            }
                            case 3 -> {
                                System.out.println("\n--- Adicionar Produto ---");
                                System.out.print("Tipo de Produto (1-Alimentar, 2-Farmacêutico): ");
                                int tipoProduto = scanner.nextInt();
                                scanner.nextLine();

                                System.out.print("Código do Produto: ");
                                String codigo = scanner.nextLine();
                                System.out.print("Nome do Produto: ");
                                String nomeProduto = scanner.nextLine();
                                System.out.print("Descrição do Produto: ");
                                String descricao = scanner.nextLine();
                                System.out.print("Quantidade: ");
                                int quantidade = scanner.nextInt();
                                System.out.print("Valor Unitário: ");
                                double valorUnitario = scanner.nextDouble();
                                scanner.nextLine();

                                if (tipoProduto == 1) {
                                    System.out.print("Tipo de Taxa (reduzida, intermediaria, normal): ");
                                    String tipoTaxa = scanner.nextLine();

                                    List<String> certificacoes = List.of(); // Certificações por padrão vazias
                                    String categoria = ""; // Categoria por padrão vazia

                                    if (tipoTaxa.equalsIgnoreCase("reduzida")) {
                                        System.out.println(
                                                "Informe as certificações (máximo 4, separadas por vírgula): ");
                                        String certInput = scanner.nextLine();
                                        certificacoes = List.of(certInput.split(","));
                                    } else if (tipoTaxa.equalsIgnoreCase("intermediaria")) {
                                        System.out.print("Informe a categoria (congelados, enlatados, vinho): ");
                                        categoria = scanner.nextLine();
                                    }

                                    System.out.print("É biológico? (true/false): ");
                                    boolean biologico = scanner.nextBoolean();
                                    scanner.nextLine();

                                    ProdutoAlimentar produto = new ProdutoAlimentar(
                                            codigo, nomeProduto, descricao, quantidade, valorUnitario,
                                            biologico, tipoTaxa, certificacoes, categoria);
                                    fatura.adicionarProduto(produto);
                                } else if (tipoProduto == 2) {
                                    System.out.print("Requer prescrição? (true/false): ");
                                    boolean prescricao = scanner.nextBoolean();
                                    scanner.nextLine();

                                    if (prescricao) {
                                        System.out.print("Nome do médico que prescreveu: ");
                                        String medico = scanner.nextLine();
                                        ProdutoFarmaceutico produto = new ProdutoFarmaceutico(
                                                codigo, nomeProduto, descricao, quantidade, valorUnitario, true, null,
                                                medico);
                                        fatura.adicionarProduto(produto);
                                    } else {
                                        System.out.print("Categoria (beleza, bem-estar, bebés, animais, outro): ");
                                        String categoria = scanner.nextLine();
                                        ProdutoFarmaceutico produto = new ProdutoFarmaceutico(
                                                codigo, nomeProduto, descricao, quantidade, valorUnitario, false,
                                                categoria, null);
                                        fatura.adicionarProduto(produto);
                                    }
                                }
                                System.out.println("Produto adicionado com sucesso!");
                            }
                            case 4 -> {
                                System.out.print("Digite o código do produto que deseja remover: ");
                                String codigoProduto = scanner.nextLine();
                                Produto produtoRemover = fatura.getProdutos().stream()
                                        .filter(p -> p.getCodigo().equals(codigoProduto))
                                        .findFirst()
                                        .orElse(null);
                                if (produtoRemover != null) {
                                    fatura.getProdutos().remove(produtoRemover);
                                    System.out.println("Produto removido com sucesso!");
                                } else {
                                    System.out.println("Produto não encontrado.");
                                }
                            }
                            case 5 -> {
                                System.out.print("Digite o código do produto que deseja atualizar: ");
                                String codigoProduto = scanner.nextLine();
                                Produto produtoAtualizar = fatura.getProdutos().stream()
                                        .filter(p -> p.getCodigo().equals(codigoProduto))
                                        .findFirst()
                                        .orElse(null);
                                if (produtoAtualizar == null) {
                                    System.out.println("Produto não encontrado.");
                                    break;
                                }

                                // Atualiza informações do produto
                                System.out.print("Novo nome do produto: ");
                                produtoAtualizar.setNome(scanner.nextLine());
                                System.out.print("Nova descrição: ");
                                produtoAtualizar.setDescricao(scanner.nextLine());
                                System.out.print("Nova quantidade: ");
                                produtoAtualizar.setQuantidade(scanner.nextInt());
                                System.out.print("Novo valor unitário: ");
                                produtoAtualizar.setValorUnitario(scanner.nextDouble());
                                scanner.nextLine();
                                System.out.println("Produto atualizado com sucesso!");
                            }
                            case 6 -> {
                                return; // Sair do menu de edição
                            }
                            default -> System.out.println("Opção inválida, tente novamente.");
                        }
                    }

                }

                case 4 -> {
                    System.out.print("Digite o número da fatura para visualizar: ");
                    String numeroFatura = scanner.nextLine();

                    // Busca a fatura pelo número
                    Fatura fatura = gerenciadorDeFaturas.getFaturas().stream()
                            .filter(f -> f.getNumero().equals(numeroFatura))
                            .findFirst()
                            .orElse(null);

                    if (fatura == null) {
                        System.out.println("Fatura não encontrada.");
                        break;
                    }

                    // Exibe os detalhes da fatura
                    System.out.println("\n--- Detalhes da Fatura ---");
                    System.out.println("Número da Fatura: " + fatura.getNumero());
                    System.out.println("Cliente: " + fatura.getCliente().getNome() + " | NIF: "
                            + fatura.getCliente().getNIF() + " | Localização: " + fatura.getCliente().getLocalizacao());
                    System.out
                            .println("Data de Emissão: " + new SimpleDateFormat("dd/MM/yyyy").format(fatura.getData()));

                    // Exibe os produtos da fatura
                    System.out.println("\n--- Produtos ---");
                    for (Produto produto : fatura.getProdutos()) {
                        double totalSemIVA = produto.calcularValorTotalSemIVA();
                        double iva = produto.calcularIVA(fatura.getCliente().getLocalizacao());
                        double totalComIVA = totalSemIVA + iva;

                        System.out.println("Código: " + produto.getCodigo() + " | Nome: " + produto.getNome());
                        System.out.printf("Descrição: %s | Quantidade: %d | Valor Unitário: %.2f%n",
                                produto.getDescricao(), produto.getQuantidade(), produto.getValorUnitario());

                        // Informações adicionais para produtos alimentares
                        if (produto.getTipoProduto() == "Alimentar") {
                            ProdutoAlimentar pa = (ProdutoAlimentar) produto;
                            double taxaBase = pa.calcularTaxaIVA(fatura.getCliente().getLocalizacao());
                            System.out.printf(
                                    "Total Sem IVA: %.2f | Taxa de IVA: %.2f%% | Valor do IVA: %.2f | Total Com IVA: %.2f%n",
                                    totalSemIVA, taxaBase * 100, iva, totalComIVA);
                            System.out.println("Tipo de Taxa: " + pa.getTipoTaxa());
                            if (pa.getCertificacoes() != null && !pa.getCertificacoes().isEmpty()) {
                                System.out.println("Certificações: " + String.join(", ", pa.getCertificacoes()));
                            }
                            if (pa.getCategoria() != null && !pa.getCategoria().isEmpty()) {
                                System.out.println("Categoria: " + pa.getCategoria());
                            }
                            System.out.println("É biológico: " + (pa.isBiologico() ? "Sim" : "Não"));
                        }

                        // Informações adicionais para produtos farmacêuticos
                        if (produto.getTipoProduto() == "Farmaceutico") {
                            ProdutoFarmaceutico pf = (ProdutoFarmaceutico) produto;
                            double taxaBase = pf.calcularTaxaIVA(fatura.getCliente().getLocalizacao());
                            System.out.printf(
                                    "Total Sem IVA: %.2f | Taxa de IVA: %.2f%% | Valor do IVA: %.2f | Total Com IVA: %.2f%n",
                                    totalSemIVA, taxaBase * 100, iva, totalComIVA);
                            System.out.println("Requer Prescrição: " + (pf.isPrescricao() ? "Sim" : "Não"));
                            if (pf.isPrescricao()) {
                                System.out.println("Médico: " + pf.getMedico());
                            } else {
                                System.out.println("Categoria: " + pf.getCategoria());
                            }
                        }

                        System.out.println("--------------------------------------");
                    }

                    // Exibe os totais da fatura
                    double totalFaturaSemIVA = fatura.calcularValorTotalSemIVA();
                    double totalFaturaIVA = fatura.calcularValorTotalDoIVA();
                    double totalFaturaComIVA = fatura.calcularValorTotalComIVA();

                    System.out.printf("\nTotal da Fatura Sem IVA: %.2f%n", totalFaturaSemIVA);
                    System.out.printf("Total do IVA: %.2f%n", totalFaturaIVA);
                    System.out.printf("Total da Fatura Com IVA: %.2f%n", totalFaturaComIVA);
                }

                case 5 -> {
                    return;
                }

                default -> System.out.println("Opção inválida, tente novamente.");
            }
        }

    }

    private static int menuEditarFaturas(Scanner scanner) {
        System.out.println("\n--- Editar Fatura ---");
        System.out.println("1. Alterar número da fatura");
        System.out.println("2. Alterar data da fatura");
        System.out.println("3. Adicionar produto");
        System.out.println("4. Remover produto");
        System.out.println("5. Atualizar produto");
        System.out.println("6. Voltar");
        System.out.print("Escolha uma opção: ");
        int opcaoEdicao = scanner.nextInt();
        scanner.nextLine();
        return opcaoEdicao;
    }

    private static int menuFaturas(Scanner scanner) {
        System.out.println("\n--- Gerenciamento de Faturas ---");
        System.out.println("1. Criar Fatura");
        System.out.println("2. Listar Faturas");
        System.out.println("3. Editar Faturas");
        System.out.println("4. Visualizar Faturas");
        System.out.println("5. Voltar");
        System.out.print("Escolha uma opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();
        return opcao;
    }

    private static void exibirEstatisticas(GerenciadorDeFaturas gerenciadorDeFaturas) {
        if (gerenciadorDeFaturas.getFaturas().isEmpty()) {
            System.out.println("Não há faturas cadastradas para exibir estatísticas.");
            return;
        }
        Estatistica estatistica = new Estatistica(gerenciadorDeFaturas.getFaturas());
        estatistica.exibirEstatisticas();
    }

    private static void salvarDados(GerenciadorDeClientes gerenciadorDeClientes,
            GerenciadorDeFaturas gerenciadorDeFaturas, Persistencia persistencia) {
        try {
            persistencia.salvarClientes(gerenciadorDeClientes.getClientes(), "clientes.dat");
            persistencia.salvarFaturas(gerenciadorDeFaturas.getFaturas(), "faturas.dat");
            System.out.println("Dados salvos com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar os dados: " + e.getMessage());
        }
    }

    private static void salvarFaturasComoTexto(GerenciadorDeFaturas gerenciadorDeFaturas, Persistencia persistencia) {
        try {
            persistencia.salvarFaturasComoTexto(gerenciadorDeFaturas.getFaturas(), "faturas.txt");
            System.out.println("Faturas exportadas com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao exportar as faturas: " + e.getMessage());
        }
    }

    private static void importarFaturasComoTexto(GerenciadorDeFaturas gerenciadorDeFaturas,
            GerenciadorDeClientes gerenciadorDeClientes, Persistencia persistencia) {
        try {
            System.out.println("Importando faturas do arquivo de texto...");
            List<Fatura> faturasImportadas = persistencia.importarFaturas("faturas.txt",
                    gerenciadorDeClientes.getClientes());

            for (Fatura faturaImportada : faturasImportadas) {
                boolean existe = gerenciadorDeFaturas.getFaturas().stream()
                        .anyMatch(f -> f.getNumero().equals(faturaImportada.getNumero()));
                if (!existe) {
                    gerenciadorDeFaturas.adicionarFatura(faturaImportada);
                    System.out.println("Fatura " + faturaImportada.getNumero() + " importada com sucesso!");
                } else {
                    System.out.println("Fatura " + faturaImportada.getNumero() + " já existe. Ignorada.");
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao importar as faturas: " + e.getMessage());
        }
    }

    private static void carregarDados(GerenciadorDeClientes gerenciadorDeClientes,
            GerenciadorDeFaturas gerenciadorDeFaturas, Persistencia persistencia) {
        try {
            gerenciadorDeClientes.getClientes().clear();
            gerenciadorDeClientes.getClientes().addAll(persistencia.carregarClientes("clientes.dat"));

            gerenciadorDeFaturas.getFaturas().clear();
            gerenciadorDeFaturas.getFaturas().addAll(persistencia.carregarFaturas("faturas.dat"));

            System.out.println("Dados carregados com sucesso!");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar os dados: " + e.getMessage());
        }
    }
}
