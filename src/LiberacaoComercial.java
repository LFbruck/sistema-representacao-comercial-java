public interface LiberacaoComercial{
    boolean estaLiberado();

    default String descricao(){
        return "Cenario lambda";
    }
} 
    

