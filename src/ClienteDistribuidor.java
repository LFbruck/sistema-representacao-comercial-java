public class ClienteDistribuidor extends Cliente {

    private int numeroAproxDeClientes;

    public ClienteDistribuidor(String nome, String uf, double limiteCredito, String codigoCliente, PorteCliente porte, int numeroAproxDeClientes){
        super(nome,uf,limiteCredito,codigoCliente,porte);
        this.numeroAproxDeClientes = numeroAproxDeClientes;
    }

    public int getNumeroDeClientes(){
        return numeroAproxDeClientes;
    }


    @Override
    public int prazoPagamentoDias(){
        return 75;
    }
    @Override
    public String prioridadeEntrega(){
        String prioridade = "Media (Com a gendamento)";
        return prioridade;
    }
}