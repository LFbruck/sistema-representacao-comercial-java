package src;

public class Cliente {

    public enum AtuacaoCliente{
        PADARIA,SUPERMERCADO,MERCADO,DISTIRBUIDOR

    }

    private String nome;
    private String uf;
    private double limiteCredito;
    private String codigoCliente;
    private AtuacaoCliente atuacao;

    public Cliente(String nome, String uf, double limiteCredito, String codigoCliente, AtuacaoCliente atuacao){
        this.nome = nome;
        this.uf = uf;
        this.limiteCredito = limiteCredito;
        this.codigoCliente = codigoCliente;
        this.atuacao = atuacao;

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

    public AtuacaoCliente getAtuacao(){
        return  atuacao;

    }
    public boolean ataualizarLimiteCredito(double novoLimite){
        if(novoLimite < 0 || novoLimite > 50000){
            return false;
        }
        this.limiteCredito = novoLimite;
        return true;
    }
    public String resumo(){
        return String.format("(%s) - %s / Uf: %s / Atuação: %s / Limite de credito: %s", codigoCliente,nome,uf,atuacao,limiteCredito);
    }


}
