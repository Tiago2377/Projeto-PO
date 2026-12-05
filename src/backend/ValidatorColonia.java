package backend;

public class ValidatorColonia {

    // Função que verifica o nome da Colónia: 
    public boolean validaNomeColonia(String nomeColonia)
    { 
        // Caso esteja vazio: 
        if(nomeColonia.trim().isEmpty()) return true; 

        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica o nome do Planeta: 
    public boolean validaNomePlaneta(String nomePlaneta)
    {
        // Caso esteja vazio: 
        if(nomePlaneta.trim().isEmpty()) return true;  
        
        // Caso não esteja vazio: 
        else return false; 
    }
}
