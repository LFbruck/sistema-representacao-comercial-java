import com.fasterxml.jackson.annotation.JsonProperty;

public class ClienteSupermercado extends Cliente implements LiberacaoComercial{

    private int numeroDeLojas;

    public ClienteSupermercado(@JsonProperty("nome") String nome,@JsonProperty("uf") String uf,@JsonProperty("limiteCredito") double limiteCredito,@JsonProperty("codigoCliente") String codigoCliente,@JsonProperty("porte") PorteCliente porte,@JsonProperty("numeroDeLojas") int numeroDeLojas){
        super(nome,uf,limiteCredito,codigoCliente,porte);
        this.numeroDeLojas = numeroDeLojas;
    }

    public int getNumeroDeLojas(){
        return numeroDeLojas;
    }


    @Override
    public int prazoPagamentoDias(){
        return 60;
    }
    @Override
    public String prioridadeEntrega(){
        String prioridade = "Alta (Com agendamento)";
        return prioridade;
    }

    @Override
    public boolean estaLiberado(){
        return getLimiteCredito() >0 && numeroDeLojas > 5;
    }
    @Override
    public String descricao() {
        return getNome();
    }
}