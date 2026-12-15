import com.fasterxml.jackson.annotation.JsonSubTypes;

import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME,include= JsonTypeInfo.As.PROPERTY, property = "tipoCliente")
@JsonSubTypes({ @JsonSubTypes.Type(value = ClientePadaria.class, name = "padaria"), @JsonSubTypes.Type(value = ClienteSupermercado.class, name = "supermercado"),@JsonSubTypes.Type(value = ClienteDistribuidor.class, name = "distribuidor")})


public abstract class Cliente {

    public enum PorteCliente{
        PEQUENO, MEDIO, GRANDE, REDE

    }

    private String nome;
    private String uf;
    private double limiteCredito;
    private String codigoCliente;
    private PorteCliente porte;

    public Cliente(String nome, String uf, double limiteCredito, String codigoCliente, PorteCliente porte){
        this.nome = nome;
        this.uf = uf;
        this.limiteCredito = limiteCredito;
        this.codigoCliente = codigoCliente;
        this.porte = porte;

    }

    public String getNome(){
        return nome;
    }
    public String getUf(){
        return uf;
    }
    public double getLimiteCredito(){
        return limiteCredito;
    }
    public String getCodigoCliente(){
        return codigoCliente;
    }

    public PorteCliente getPorte(){
        return  porte;

    }
    public boolean atualizarLimiteCredito(double novoLimite){
        if(novoLimite < 0 || novoLimite > 50000){
            return false;
        }
        this.limiteCredito = novoLimite;
        return true;
    }
    public String resumo(){
        return String.format("\n(%s) - %s / Uf: %s / Atuação: %s / Limite de credito: %s", codigoCliente,nome,uf,porte,limiteCredito);
    }

    public void aprovarPedido(double valorPedido) throws OperacaoComercialException{
        if(valorPedido <= 0){
            throw new  OperacaoComercialException("Não permitido: valor do pedido tem que ser maior que R$0.");

        }

        if(valorPedido > getLimiteCredito()){
            throw new OperacaoComercialException("Limite de credito excedido! Valor pedido: " + valorPedido + " - Limite Atual: " + getLimiteCredito());
            
        }
    }

    public abstract int prazoPagamentoDias();
    public abstract String prioridadeEntrega();


}
