import java.util.Scanner;

public class SistemaRepresentacaoComercial{
    public static void main(String[] args){
        System.out.println(" --- BEM VINDO AO SISTEMA DE REPRESENTAÇÃO COMERCIAL --- ");
        System.out.println("Versão do java: " + System.getProperty("java.version") );
        System.out.println("Nome do sistema: " + System.getProperty("os.name") );

        Scanner scanner = new Scanner(System.in);
        int opcao = -1;
     
        do{

            System.out.println("Selecione uma opcão: ");
            System.out.println("1 - Analise de NF (valores/atrasos)");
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
        System.out.println("(1) - Para usar dados padroes do sistema");
        System.out.println("(2) - Para inserir dados proprios novos");
        System.out.println("(0) - Sair");
        int opcao = -1;
        

        do{
            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1:
                    
                    break;
                
                case 2: 
                    while (true) {
                        System.out.println("Insira o Numero da NF,Nome Cliente, UF(estado) e Codigo (Exemplo campo1;campo2;campo3;codigo): ");
                        String dadosParaNormalizar = scanner.nextLine();

                        if(dadosParaNormalizar == null || dadosParaNormalizar.isBlank() ){
                            System.out.println("INVALIDO: Dados não pode ser vazios");
                            continue;
                        }
                        String[] dados = dadosParaNormalizar.split(";", -1);

                        if(dados.length!=4){
                            System.out.println("INVALIDO: Os dados devem possuir exatamente 4 campos");
                            continue;
                        }
                    break;

                default:
                    System.out.println("INVALIDO: Escolha uma opção valida");
                    break;
                }
            }
        }while (opcao != 0);
        
    }


            
        
    }




}