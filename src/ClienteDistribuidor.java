import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ClienteDistribuidor extends Cliente implements LiberacaoComercial {

    private int numeroAproxDeClientes;
    @JsonCreator
    public ClienteDistribuidor(@JsonProperty("nome") String nome,@JsonProperty("uf") String uf,@JsonProperty("limiteCredito") double limiteCredito,@JsonProperty("codigoCliente") String codigoCliente,@JsonProperty("porte") PorteCliente porte,@JsonProperty("numeroDeClientes") int numeroAproxDeClientes){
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