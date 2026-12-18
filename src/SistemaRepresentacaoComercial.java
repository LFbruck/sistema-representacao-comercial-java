import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilterWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator;




public class SistemaRepresentacaoComercial{
    public static void main(String[] args){

        Cliente[] clientesCadastrados = { 
            new ClientePadaria("Padaria Manchester", "MG", 10000, "IU7654", Cliente.PorteCliente.PEQUENO,4),
            new ClienteDistribuidor("Fleipan","MG", 300000, "PP8323", Cliente.PorteCliente.MEDIO, 387),
            new ClienteSupermercado("Grupo Bahamas","MG", 900000, "AS2394", Cliente.PorteCliente.GRANDE,85)
        };

        ClientePadaria padariaTesteInterface = new ClientePadaria("Padaria Manchester", "MG", 10000, "IU7654", Cliente.PorteCliente.PEQUENO,4);
        ClienteDistribuidor distirbuidorTesteInterface = new ClienteDistribuidor("Fleipan","MG", 300000, "PP8323", Cliente.PorteCliente.MEDIO, 387);
        ClienteSupermercado supermercadoTesteInterface = new ClienteSupermercado("Grupo Bahamas","MG", 900000, "AS2394", Cliente.PorteCliente.GRANDE,85);

        LiberacaoComercial liberacaoComercialSemEstado = () -> true;
        LiberacaoComercial[] liberados = {
            padariaTesteInterface,distirbuidorTesteInterface,supermercadoTesteInterface,liberacaoComercialSemEstado
        };

        String[] empresasRepresentadas = {"Buaiz Alimentos","Baly Brasil","Intencion"};

        String[][] catalogoProdutos = {
        {"Farinha de Trigo Numero Um 1Kg","Farinha Extra-Clara 25Kg","Mistura p/ Bolo Regina 400g","Mistura p/ Brownie Regina 400g"},
        {"Baly Kids 220ml","Energetico Baly 1L","Energetico Baly 2L","Energetico Baly 473ml"},
        {"Gin Intencion 900ml","Ice Limão Intencion 250ml","Master Gold 90ml","Vodka Intencion 900ml"}
        };
        int[][] identificadoresProdutos = {
            { 1, 2, 3, 4 }, 
            { 1, 2, 3, 4 },    
            { 1, 2, 3, 4 }     
};

        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        System.out.println(" --- BEM VINDO AO SISTEMA DE REPRESENTAÇÃO COMERCIAL --- ");
        System.out.println("Versão do java: " + System.getProperty("java.version") );
        System.out.println("Nome do sistema: " + System.getProperty("os.name") );
     
        do{

            System.out.println("\nSelecione uma opcão: ");
            System.out.println("1 - Aprovação de Pedido - Analise de NF (valores/atrasos)");
            System.out.println("2 - Normalização de Dados");
            System.out.println("3 - Visualizar Clientes Cadastrados no Sistema/Alteração de limite de credito (Interface)");
            System.out.println("4 - Verificar Clientes Liberados");
            System.out.println("5 - Fazer Novo Pedido (*Tratamento de exceções)");
            System.out.println("6 - Historico de Pedidos/Operações");
            System.out.println("7 - Empresas/Produtos Representados (*Busca binaria)");
            System.out.println("8 - Carteira de Clientes *Exercicio 11 (JSON/Resumo/Filtro)");
            System.out.println("9 - Buscar Clientes por Estado (*Exercicio 12)");
            System.out.println("10 - Cadastrar Novo Cliente (Padaria,Supermercado,Distribuidor)");
           
            System.out.println("0 - SAIR");
            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {  
            case 0:
                System.out.println("Finalizando do sistema.....");
                System.out.println("Dev: Luiz Filipe Bruck Reis Mattos (AT - Java)");
                break;
            case 1:
                analiseNotaFiscal(scanner);
                break;

            case 2:
                normalizadorDeRegistros(scanner);
                break;
            case 3:
                System.out.println("---> Clientes Cadastrados:");
                String alterar;
                if(clientesCadastrados == null || clientesCadastrados.length ==0){
                    System.out.println("Nenhum clinte ativo cadastrado");

                }else{
                    for(Cliente cliente : clientesCadastrados){
                        System.out.println(cliente.resumo());
                        System.out.printf("Prazo: %s Dias - Prioridade Entrega: %s %n", 
                        cliente.prazoPagamentoDias(), cliente.prioridadeEntrega());

                        if(cliente instanceof ClientePadaria padaria){
                            System.out.printf("Numero de padeiros: %s \n", padaria.getNumeroDePadeiros());
                        }else if(cliente instanceof ClienteDistribuidor distribuidor){
                            System.out.printf("Numero de clientes atendidos por esse cleinte: %s \n", distribuidor.getNumeroDeClientes());
                            
                        }else if(cliente instanceof ClienteSupermercado supermercado){
                            System.out.printf("Numero de Lojas do Cliente: %s \n" , supermercado.getNumeroDeLojas());
                        }
                    }

                    for(Cliente cliente : clientesCadastrados){
                        System.out.println("\n----> Alteração Limite:");
                        System.out.println(cliente.resumo());
                        System.out.println("Deseja alterar o limite de credito do cliente? (Sim/Não (proximo) 0 Sair): ");
                        alterar = scanner.nextLine();
                        if(alterar.equals("0")){
                            break;
                        }

                        if(alterar.trim().toUpperCase().equals("SIM")){
                            System.out.println("Insira o novo limite de credito (para alterar deve estar entre 0 e 50mil): ");
                            double novoLimite = scanner.nextDouble();
                            scanner.nextLine();
                            boolean atualizacaoFeita = cliente.atualizarLimiteCredito(novoLimite);
                            if(atualizacaoFeita){
                                System.out.println("Sucesso novo limite de credito do cliente atualziado para: R$" + novoLimite);
                            }else{
                                System.out.println("INVALIDO: Não foi possivel atualiz o limite do cliente");
                            }
                        }
                        
                    }
                }break;

            case 4:
                System.out.println("\n --> Verifcação de Liberação comercial: ");
                for(LiberacaoComercial item: liberados){
                    System.out.printf("Cliente (%s) - liberado?: %s%n" ,item.descricao(), item.estaLiberado());
                }
                break;

            case 5:
                int tentativasOperacao = 0;
                System.out.println("------------------");
                System.out.println("----> Novo pedido ");
                

                for(int i=0; i< clientesCadastrados.length; i+=1){
                    System.out.printf("%d - %s (Limite: R$%s): %n", i+1,clientesCadastrados[i].getNome(),clientesCadastrados[i].getLimiteCredito() );
                
                    
                }
                System.out.println("Escolha o numero do cleinte que deseja fazer o pedido: ");
                int escolhaCliente = Integer.parseInt(scanner.nextLine().trim()) -1;

                if(escolhaCliente < 0 || escolhaCliente >= clientesCadastrados.length){
                    System.out.println("Escolha invalida. Cancelando...");
                    break;
                }

                Cliente clienteSelecionado = clientesCadastrados[escolhaCliente];
                System.out.println("Informe o valor total do pedido R$:");
                double valorPedido = Double.parseDouble(scanner.nextLine().trim().replace(",","."));

                String status = "SUCESSO";
                try{
                    clienteSelecionado.aprovarPedido(valorPedido);
                    System.out.printf("O pedido para o %s, no valor de R$%.2f, foi aprovado com sucesso!",clienteSelecionado.getNome(),valorPedido);
                
                
                }catch(OperacaoComercialException e){
                    status = "FALHA: "+ e.getMessage();
                    System.out.println("Erro: Limite invalido:  " +e.getMessage());
                }finally{
                    tentativasOperacao +=1;
                    registrarHistorico("Tentativa " + tentativasOperacao + " - Cliente: " +
                    clienteSelecionado.getNome() + " - Valor Pedido: R$" + valorPedido + "-> " + status );
                }
                break;

            case 6:
                exibirHistorico();
                break;

            case 7:
                System.out.println("\\n----------------------------");
                System.out.println("--->    EMPRESAS REPRESENTADAS: ");

                for(int i=0; i< empresasRepresentadas.length; i+=1){
                    System.out.printf("(%d) - %s%n", i+1, empresasRepresentadas[i]);

                }
                System.out.println("\nSelecione de qual empresa voce quer visualizar os produtos: ");
                int idEmpresa = Integer.parseInt(scanner.nextLine().trim())-1;

                if(idEmpresa < 0 || idEmpresa >= identificadoresProdutos.length){
                    System.out.println("Opcão invalida... de volta ao menu...");
                    break;
                }

                int[] idProdutos = identificadoresProdutos[idEmpresa];
                String[] linhaNomes = catalogoProdutos[idEmpresa];
                System.out.printf("\nProdutos da %s:%n", empresasRepresentadas[idEmpresa]);

                for(int x=0; x< idProdutos.length;x+=1){
                    System.out.printf("%d - %s%n", idProdutos[x], linhaNomes[x]);

                }
                System.out.println("Digite o numero do produto que voce que fazer a busca: ");

                int numeroAlvo = Integer.parseInt(scanner.nextLine().trim());
                int colunaEncontrada = buscarProdutoLinha(idProdutos, numeroAlvo);

                if(colunaEncontrada !=-1){
                    System.out.printf("Busca encontrada! Numero %d (%s) --> Linha %d / Coluna %d.%n", numeroAlvo, linhaNomes[colunaEncontrada],idEmpresa,colunaEncontrada);


                }else{
                    System.out.println("Erro: Numero não encontrada nessa empresa escolhida");
                }

                System.out.println("\n----------------------------------------------");
                System.out.println("As 3 buscas que o exercico pediu:");

                int buscaExistente1 = buscarProdutoLinha(identificadoresProdutos[0], 1);
                int buscaExistente2= buscarProdutoLinha(identificadoresProdutos[2],4);
                int buscaInexistente = buscarProdutoLinha(identificadoresProdutos[1],99);

                System.out.println("Busca 1 EXISTENTE ( id=1/linha=0): " + (buscaExistente1!=-1 ? "encotrada na linha 0, coluna: "
                + buscaExistente1 + "(" + catalogoProdutos[0][buscaExistente1] + ")": "nao encontrado"));

                 System.out.println("Busca 2 EXISTENTE ( id = 4 / linha 2): " + (buscaExistente2!=-1 ? "encotrada na linha 2, coluna: "
+ buscaExistente2 + "(" + catalogoProdutos[2][buscaExistente2] + ")": "nao encontrado"));

                System.out.println("Busca 3 INEXISTENTE ( id = 99 / linha = 1): " + (buscaInexistente!=-1 ? "encotrada na linha 1, coluna: "+ buscaInexistente + "(" + catalogoProdutos[0][buscaExistente1] + ")": "nao encontrado"));

                break;

            case 8:
                executarModuloJson(clientesCadastrados);
                break;
            case 9:

                System.out.println("\n------------------------------------");
                System.out.println("----> Busca de Clientes por Estado e Destaques:");
                

                List<Cliente> carteiraBusca = new ArrayList<>();
                carteiraBusca.add(new ClienteDistribuidor("Fabrica de Doces Brasil", "MG", 140000.0, "DI0101", Cliente.PorteCliente.MEDIO, 95));
                carteiraBusca.add(new ClienteSupermercado("Royal Supermercados", "RJ", 520000.0, "SM0201", Cliente.PorteCliente.GRANDE, 24));
                carteiraBusca.add(new ClientePadaria("Padaria Milkpao", "MG", 12000.0, "PA0102", Cliente.PorteCliente.PEQUENO, 3));
                carteiraBusca.add(new ClienteDistribuidor("Stock Atacrejo", "RJ", 260000.0, "DI0201", Cliente.PorteCliente.MEDIO, 160));
                carteiraBusca.add(new ClienteSupermercado("Supermercado Perola", "RJ", 185000.0, "SM0202", Cliente.PorteCliente.MEDIO, 9));
                carteiraBusca.add(new ClienteSupermercado("Bramil Supermercados", "RJ", 610000.0, "SM0203", Cliente.PorteCliente.GRANDE, 32));
                carteiraBusca.add(new ClientePadaria("Padaria Agua na Boca", "MG", 32000.0, "PA0103", Cliente.PorteCliente.MEDIO, 6));
                carteiraBusca.add(new ClientePadaria("Padaria Pra Lis", "MG", 14500.0, "PA0104", Cliente.PorteCliente.PEQUENO, 3));
                for (Cliente c : clientesCadastrados) {
                    carteiraBusca.add(c);
                }
                System.out.println("Informe a UF que deseja filtrar (ex: MG / RJ): ");
                String ufBusca = scanner.nextLine().trim().toUpperCase();
                List<Cliente> clientesFiltrados = filtrarClientes(carteiraBusca,cliente -> cliente.getUf().equalsIgnoreCase(ufBusca));

                if (clientesFiltrados.isEmpty()) {
                    System.out.println("Nenhum cliente de " + ufBusca + " encontrado.");
                } else {
                    System.out.printf("\n Clientes encontrados em %s (%d):%n", ufBusca, clientesFiltrados.size());
                    for (Cliente c : clientesFiltrados) {
                        System.out.printf("-> [%s] %s (%s) - Limite: R %.2f%n",c.getCodigoCliente(), c.getNome(), c.getPorte(), c.getLimiteCredito());
                    }

                    System.out.println("\n---> Destaques Comerciais (Pattern Matchinng) :");
                    for (Cliente c : clientesFiltrados) {
                        DestaqueComercial destaque = new DestaqueComercial(c, "Cliente ativo na região de " + ufBusca);apresentarDestaque(destaque);
                    }
                }
                break;

            case 10:
                System.out.println("\n-------------------------");
                System.out.println("---> Cadastrar novo cliente: ");

                System.out.println("1- Padaria");
                System.out.println("2- Supermercado");
                System.out.println("3- Distribuidor");
                System.out.println("escolha o tipo de cliente que quer cadastra: ");
                int tipoCliente = Integer.parseInt(scanner.nextLine().trim());

                if(tipoCliente<1 || tipoCliente> 3){
                    System.out.println("Escolha invalida... cancelando");
                    break;
                }
                System.out.print("Nome do cliente: ");
                String nome = scanner.nextLine().trim();
                System.out.print("UF (MG,RJ): ");
                String uf = scanner.nextLine().trim().toUpperCase();
                System.out.print("Limite de credito (Passará por avaliação interna): ");
                double limiteCredito = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));

                System.out.print("Codigo cliente (ex: PA0105): ");
                String codigoCliente = scanner.nextLine().trim().toUpperCase();
                System.out.println("Porte do cliente(1-PEQUENO/2-MEDIO/3-GRANDE/4-REDE): ");
                int porteEscolhido = Integer.parseInt(scanner.nextLine().trim());

                Cliente.PorteCliente porte = switch (porteEscolhido) {
                    case 1 -> Cliente.PorteCliente.PEQUENO;
                    case 2 -> Cliente.PorteCliente.MEDIO;
                    case 3 -> Cliente.PorteCliente.GRANDE;
                    case 4 -> Cliente.PorteCliente.REDE;
                    default -> Cliente.PorteCliente.PEQUENO;
                };
                Cliente novoCliente = null;

                if (tipoCliente == 1) {
                    System.out.print("Numero de pedeiros: ");
                    int qtd = Integer.parseInt(scanner.nextLine().trim());
                    novoCliente = new ClientePadaria(nome, uf, limiteCredito, codigoCliente, porte, qtd);
                } else if (tipoCliente == 2) {
                    System.out.print("Numero de lojas: ");
                    int qtd = Integer.parseInt(scanner.nextLine().trim());
                    novoCliente = new ClienteSupermercado(nome, uf, limiteCredito, codigoCliente, porte, qtd);
                } else {
                    System.out.print("Numero de clientes atendidos: ");
                    int qtd = Integer.parseInt(scanner.nextLine().trim());
                    novoCliente = new ClienteDistribuidor(nome, uf, limiteCredito, codigoCliente, porte, qtd);
                }
                

                Cliente[] novaLista = new Cliente[clientesCadastrados.length + 1];
                for (int i = 0; i < clientesCadastrados.length; i++) {
                    novaLista[i] = clientesCadastrados[i];
                }

                novaLista[clientesCadastrados.length] = novoCliente;

                clientesCadastrados = novaLista;
                System.out.println("O cliente foi cadastrado com sucesso!" + novoCliente.resumo());

                break;
            default:
                System.out.println("Erro: opcao invalida!");
                break;
            }
            
        }while(opcao != 0);
        scanner.close();


        
    }

    public static void analiseNotaFiscal( Scanner scanner){


        int totalNfProcessadass = 0;
        int situacoesValidas = 0;
        int situacoesInvalidas = 0;
        double valorTotalAcumuladoNF = 0.0;
        double prazosDePagamento = 0;

        System.out.println("-- ANALISE DE NF DE PEDIDOS: ");

        while(true){
            System.out.println("\n (0-Sair) Insira o valor total do pedido(NF): ");
            double valorNF = scanner.nextDouble();
            double valorFinalNF = valorNF;
            double penalidade = 0;

            if(valorNF == 0){
                
                break;
            }
            if(valorNF< 0){
                System.out.println("INVALIDO: Valor da nota deve ser > 0");
                situacoesInvalidas +=1;
                continue;
            }
            valorTotalAcumuladoNF += valorNF;

            totalNfProcessadass+=1;

            System.out.println(" Insira o Prazo de Pagamento em dias do pedido: ");
            int prazoPagamento = scanner.nextInt();
            prazosDePagamento += prazoPagamento; 

            System.out.println("Esse cliente ja possui NF em atraso? (S)/(N): ");
            String atraso = scanner.next().toUpperCase();
            String classificacaoSituacao = "DENTRO DO PRAZO (REGULAR)";
            if(atraso.equals("S")){
                System.out.println("Dias de atraso no pagamento: ");
                int diasAtraso = scanner.nextInt();

                if(diasAtraso <= 0){
                    situacoesInvalidas+=1;
                    System.out.println("INVALIDO: para um cliente com atraso, dias deve ser maior que 0");
                    
                    continue;
                }
                

                
                if(diasAtraso > 0){
                    penalidade = valorNF * 0.01 * diasAtraso;

                    
                    if(diasAtraso> 0 && diasAtraso<=5){
                        classificacaoSituacao = "ALERTA";
                    }else if(diasAtraso> 5 || valorNF >= 50000){
                        classificacaoSituacao = "SUSPENSO! ATRASO GRAVE";
                    }
                }
                valorFinalNF = valorNF + penalidade;
                valorTotalAcumuladoNF += penalidade;
            }
            situacoesValidas += 1;

            String tamanhoCliente;
            if(valorNF >= 100000){
                tamanhoCliente = "GRANDE";
            }else if(valorNF >= 50000){
                tamanhoCliente = "MEDIO";
            }else{
                tamanhoCliente = "PEQUENO";
            }

            System.out.printf("Porte: %s - Situaçao: %s - Penalidade: R$ %s - Valor Final a pagar: R$ %.2f%n",tamanhoCliente,classificacaoSituacao,penalidade, valorFinalNF );


        }
        double prazoDePagamentoMedio = prazosDePagamento/totalNfProcessadass;

        System.out.println("---> RESUMO DAS NFs PROCESSADAS: ");
        System.out.println("Total NF processadas: " + totalNfProcessadass);
        System.out.println("Prazo de pagamento médio: " + prazoDePagamentoMedio);
        System.out.println("Situações invalidas: " + situacoesInvalidas);
        System.out.println("Situacoes Validas: " + situacoesValidas);
        System.out.println("Valor total acumulaod das NF: "+ valorTotalAcumuladoNF);
        

        


    }

    public static void normalizadorDeRegistros(Scanner scanner){
        System.out.println("---> Normalização de dados"); 
        
        int opcao = -1;
        

        do{

            System.out.println("(1) - Para usar dados padroes do sistema");
            System.out.println("(2) - Para inserir dados proprios novos");
            System.out.println("(0) - Sair");
            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {

                case 0:
                    break;
                case 1:
                    String[] dadosPadrao = {"1045;BAHAMAS SA;MG;SM-0011",
                    "4522;SUPER ROYAL;RJ;SM-0002",
                    "7776;BRAMIL SM;RJ;SM-0003","2784;DISPROPAN ;MG",
                    "9621;COMERCIAL PORTO;RJ;DS-0005"}; 
                    
                    for(String cliente : dadosPadrao){
                        if(cliente == null || cliente.isBlank()){
                            System.out.println("INVALIDO: Cliente vazio");
                            continue;
                        }

                        String[] dados = separarCampo(cliente);
    
                        if(dados.length !=4){
                            System.out.println("INVALIDO: Cliente com dado faltando (DISPROPAN)");
                            continue;
                        }

                        String numeroNF = dados[0].trim();
                        String nomeCliente = dados[1].trim();
                        String estadoCliente = dados[2].trim();
                        String codigoCliente = dados[3].trim(); 
                        
                        String codigoClienteNormalizado = normalizarCodigo(codigoCliente);
                        boolean valido =codigoValido(codigoClienteNormalizado);
                        String status;
                        status = valido ? "VALIDO" : "INVALIDO";
                        System.out.printf("Numero NF: %s - Nome: %s - UF: %s - Codigo Cleinte: %s - Status: %s%n", 
                        numeroNF,nomeCliente, estadoCliente,codigoClienteNormalizado,status );


                    }
                    System.out.println("------------------------------------------");
                    System.out.println("\n Deseja normalizar novos dados? (S/N): ");
                    String continuar = scanner.nextLine().trim().toUpperCase();
                    if(continuar.equals("S")){
                        continue;
                    }else{
                        opcao = 0;
                    }

                    break;
                
                case 2: 
                    while (true) {
                        System.out.println("Insira o Numero da NF,Nome Cliente, UF(estado) e Codigo (Exemplo campo1;campo2;campo3;codigo): ");
                        String dadosParaNormalizar = scanner.nextLine();

                        if(dadosParaNormalizar == null || dadosParaNormalizar.isBlank() ){
                            System.out.println("INVALIDO: Dados não pode ser vazios");
                            continue;
                        }
                        String[] dados = separarCampo(dadosParaNormalizar);

                        if(dados.length!=4){
                            System.out.println("INVALIDO: Os dados devem possuir exatamente 4 campos");
                            continue;
                        }

                        for(String cliente : dados){
                            if(cliente == null || cliente.isBlank()){
                                System.out.println("INVALIDO: Cliente vazio");
                                break;
                            }
                        }

                        String numeroNF = dados[0].trim();
                        String nomeCliente = dados[1].trim();
                        String estadoCliente = dados[2].trim();
                        String codigoCliente = dados[3].trim(); 
                        
                        String codigoClienteNormalizado = normalizarCodigo(codigoCliente);
                        boolean valido = codigoValido(codigoClienteNormalizado);
                        String status;
                        status = valido ? "VALIDO" : "INVALIDO";
                        System.out.printf("Numero NF: %s - Nome: %s - UF: %s - Codigo Cleinte: %s - Status: %s%n", 
                        numeroNF,nomeCliente, estadoCliente,codigoClienteNormalizado,status );
                        
                        System.out.println("------------------------------------------");
                    System.out.println("\n Deseja normalizar novos dados? (S/N): ");
                     continuar = scanner.nextLine().trim().toUpperCase();
                    if(continuar.equals("S")){
                        continue;
                    }else{
                        opcao = 0;
                    }
                    break;
                    }

                default:
                    System.out.println("INVALIDO: Escolha uma opção valida");
                    break;
                }
        }while(opcao != 0);
  
        
    }

    public static String[] separarCampo(String linha){
        return linha.split(";", -1);

    }

    public static String normalizarCodigo(String codigo){
       return codigo.trim().toUpperCase().replace("-","").replace(" ","");

    }

    public static boolean codigoValido(String codigo){
        boolean valido = codigo.length() == 6;
        if(valido){
            for (int i=0; i< 2;i+=1){
                if(!Character.isLetter(codigo.charAt(i))){
                    valido = false;
                    break;
                }
                }
        }

        if(valido){
            for(int i=2; i<6;i+=1){
                if(!Character.isDigit(codigo.charAt(i))){
                    valido = false;
                    break;
                    }
                }
        }
        return valido;

    }
    public static boolean[] codigoValido(String[] codigos){

        boolean[] resultados = new boolean[codigos.length];
        for(int i=0; i< codigos.length;i+=1){
            resultados[i] = codigoValido(codigos[i]);

        }
        return resultados;

    }

    public static void registrarHistorico(String linha){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("historico_pedidos.txt", true))) {

            writer.write(linha);
            writer.newLine();

            
        }catch(IOException e){
            System.out.println("Erro na gravação do historico de oprações: " + e.getMessage());
        }
    }
    public static void exibirHistorico(){
        File arquivo = new File("historico_pedidos.txt");

        if(!arquivo.exists()){
            System.out.println("Nenhum pedido registrando ainda. Realize um novo pedido na opção (5)");
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
        String linha;
        boolean temConteudo = false;
        System.out.println("---------------------------------------");
        System.out.println("----> Historico de pedidos:");
        while ((linha = reader.readLine()) != null) {
            System.out.println(linha);
            temConteudo = true;
        }
    }catch (IOException e) {
        System.out.println("Erro no historico: " + e.getMessage());
    }
            
        
}
    public static int buscarProdutoLinha(int[] linha, int produtoAlvo){
        int inicio = 0;
        int fim = linha.length -1;

        while(inicio <= fim){
            int meio = inicio + (fim -inicio)/2;
            if(linha[meio] == produtoAlvo){
                return meio;
            }else if( produtoAlvo< linha[meio]){
                fim = meio -1;
            }else{
                inicio = meio +1;
            }

        }
        return -1;
        
    }

    public static int contarClientesPorPorte(List<Cliente> listaClientes, Cliente.PorteCliente porte){
        int contador = 0;
        for(Cliente cliente: listaClientes){
            if(cliente.getPorte() == porte){
                contador +=1;
            }
        }
        return contador;
    }

    public static void executarModuloJson(Cliente[] clientesCadastrados){

        
        List<Cliente> carteiraClientes = new ArrayList<>();
        carteiraClientes.add(new ClienteDistribuidor("Fabrica de Doces Brasil", "MG", 140000.0, "DI0101", Cliente.PorteCliente.MEDIO, 95));
        carteiraClientes.add(new ClienteSupermercado("Royal Supermercados", "RJ", 520000.0, "SM0201", Cliente.PorteCliente.GRANDE, 24));
        carteiraClientes.add(new ClientePadaria("Padaria Milkpao", "MG", 12000.0, "PA0102", Cliente.PorteCliente.PEQUENO, 3));
        carteiraClientes.add(new ClienteDistribuidor("Stock Atacrejo", "RJ", 260000.0, "DI0201", Cliente.PorteCliente.MEDIO, 160));
        carteiraClientes.add(new ClienteSupermercado("Supermercado Perola", "RJ", 185000.0, "SM0202", Cliente.PorteCliente.MEDIO, 9));
        carteiraClientes.add(new ClienteSupermercado("Bramil Supermercados", "RJ", 610000.0, "SM0203", Cliente.PorteCliente.GRANDE, 32));
        carteiraClientes.add(new ClientePadaria("Padaria Agua na Boca", "MG", 32000.0, "PA0103", Cliente.PorteCliente.MEDIO, 6));
        carteiraClientes.add(new ClientePadaria("Padaria Pra Lis", "MG", 14500.0, "PA0104", Cliente.PorteCliente.PEQUENO, 3));

        for (Cliente cliente : clientesCadastrados){
            carteiraClientes.add(cliente);
        }
        System.out.println("\n ---> Coleções, Lmabda e Resumo: ");
        
        System.out.println("Total de Clientes ativos na carteira: " + carteiraClientes.size());

        int clientesGrande = contarClientesPorPorte(carteiraClientes, Cliente.PorteCliente.GRANDE);
        System.out.println("\nCliente de porte Grande: " + clientesGrande);
        int clientesMedio = contarClientesPorPorte(carteiraClientes, Cliente.PorteCliente.MEDIO);
        System.out.println("Cliente de porte Medio: " + clientesMedio);
        int clientesPequeno = contarClientesPorPorte(carteiraClientes, (Cliente.PorteCliente.PEQUENO));
        System.out.println("Cliente de porte pequeno: " + clientesPequeno);

        List<String> nomesOrdenados = new ArrayList<>();
        for(Cliente cliente : carteiraClientes){
            nomesOrdenados.add(cliente.getNome()); 
        }
        
        Collections.sort(nomesOrdenados);

        System.out.println("\nNome dos clientes ordenados: " + nomesOrdenados);

        double limiteMinimoFiltro = 500000.0;
        List<Cliente> clientesAltoLimite = carteiraClientes.stream().filter(cliente -> cliente.getLimiteCredito()
     >= limiteMinimoFiltro).toList();
        System.out.printf("%n Cliente com limite maior que R$%.2f (filtro lambda): %n", limiteMinimoFiltro);

        for(Cliente cliente : clientesAltoLimite){
            System.out.printf("Cliente: %s - %s - Limite: R$%.2f%n", cliente.getNome(), cliente.getUf(), cliente.getLimiteCredito());

    
        }

        double somaLimites = 0;
        for(Cliente cliente : carteiraClientes){
            somaLimites += cliente.getLimiteCredito();
        }
        ResumoSistema resumo = new ResumoSistema(carteiraClientes.size(), clientesGrande, somaLimites);
        System.out.println("\n------------------------------------");
        System.out.println("---> Resumo da Carteira (record):");
        System.out.println("Total de clientes: " + resumo.totalClientes());
        System.out.println("Total clientes porte GRANDE: " + resumo.totalGrandePorte());
        System.out.printf("Soma dos limites de credito: R$ %.2f%n", resumo.somaLimitesCredito());

        File arquivoJson = new File("carteira_clientes.json");
        ObjectMapper mapper = new ObjectMapper();
        


        try {
            mapper.writerFor(new TypeReference<List<Cliente>>() {})
                  .withDefaultPrettyPrinter()
                  .writeValue(arquivoJson, carteiraClientes);
            System.out.println("\nCarteira salva em JSON com Sucesso em: " + arquivoJson.getAbsolutePath());

            List<Cliente> carteiraCarregada = mapper.readValue(
                    arquivoJson,
                    new TypeReference<List<Cliente>>() {}
            );
            System.out.println("Carteira de cliente foi lida do JSON com sucesso! Clientes carregados: " + carteiraCarregada.size());
            for (Cliente c : carteiraCarregada) {
                System.out.printf("  - [%s] %s (%s) -- Limite: R$ %.2f%n",
                        c.getClass().getSimpleName(), c.getNome(), c.getUf(), c.getLimiteCredito());
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar/ler JSON  " + e.getMessage());
        }


    }
    

    public static List<Cliente> filtrarClientes(List<Cliente> clientes, FiltroCliente filtroCliente){
        List<Cliente> resultado = new ArrayList<>();

        for(Cliente cliente: clientes){
            if(filtroCliente.testar(cliente)){

                resultado.add(cliente);
            }
        }

        return resultado;
    }
    public static void apresentarDestaque(DestaqueComercial destaque){
        Cliente cliente = destaque.cliente();

        String mensagm = switch(cliente){

            case ClientePadaria padarias -> "Tipo Padaria (Fornos) - Motivo: " + destaque.justificava();
            case ClienteSupermercado supermercado -> "Tipo: Supermercado - Lojas: " + supermercado.getNumeroDeLojas();
            case ClienteDistribuidor distribuidor -> "Tipo: Distirbuidor -  Clientes atendidos: " + distribuidor.getNumeroDeClientes();

            default -> "Tipo:padrao - " + destaque.justificava();

        
        };
        System.out.printf("Destaque: %s (%s) ---> %s%n", cliente.getNome(), cliente.getUf(), mensagm);
    }
}