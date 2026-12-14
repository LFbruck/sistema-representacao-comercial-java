public class ClientePadaria extends Cliente {

    private int numeroDePadeiros;

    public ClientePadaria(String nome, String uf, double limiteCredito, String codigoCliente, PorteCliente porte, int numeroDePadeiros){
        super(nome,uf,limiteCredito,codigoCliente,porte);
        this.numeroDePadeiros = numeroDePadeiros;
    }

    public int getNumeroDePadeiros(){
        return numeroDePadeiros;
    }


    @Override
    public int prazoPagamentoDias(){
        return 30;
    }
    @Override
    public String prioridadeEntrega(){
        String prioridade = "Baixa";
        return prioridade;
    }
}
