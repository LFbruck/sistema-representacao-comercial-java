import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ClientePadaria extends Cliente  implements LiberacaoComercial{

    private int numeroDePadeiros;
    
    @JsonCreator
    public ClientePadaria(@JsonProperty("nome") String nome,@JsonProperty("uf") String uf,@JsonProperty("limiteCredito")  double limiteCredito, @JsonProperty("codigoCliente") String codigoCliente, @JsonProperty("porte") PorteCliente porte,@JsonProperty("numeroDePadeiros") int numeroDePadeiros){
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

    @Override
    public boolean estaLiberado(){
        return getLimiteCredito() >0 && numeroDePadeiros >= 1;
    }

    @Override
    public String descricao() {
        return getNome();
    }
}
