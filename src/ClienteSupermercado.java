public class ClienteSupermercado extends Cliente {

    private int numeroDeLojas;

    public ClienteSupermercado(String nome, String uf, double limiteCredito, String codigoCliente, PorteCliente porte, int numeroDeLojas){
        super(nome,uf,limiteCredito,codigoCliente,porte);
        this.numeroDeLojas = numeroDeLojas;
    }

    public int getNumeroDeLojas(){
        return numeroDeLojas;
    }


    @Override
    public int prazoPagamentoDias(){
        return 75;
    }
    @Override
    public String prioridadeEntrega(){
        String prioridade = "Alta (Com agendamento)";
        return prioridade;
    }
}