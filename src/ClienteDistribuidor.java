public class ClienteDistribuidor extends Cliente implements LiberacaoComercial {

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
        String prioridade = "Media (Com agendamento)";
        return prioridade;
    }

    @Override
    public boolean estaLiberado(){
        return getLimiteCredito() >0 && numeroAproxDeClientes >= 5;
    }
    @Override
    public String descricao() {
        return getNome();
    }
}