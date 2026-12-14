public class ClientePadaria extends Cliente  implements LiberacaoComercial{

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

    @Override
    public boolean estaLiberado(){
        return getLimiteCredito() >0 && numeroDePadeiros >= 1;
    }

    @Override
    public String descricao() {
        return getNome();
    }
}
