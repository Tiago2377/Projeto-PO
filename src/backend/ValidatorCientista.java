package backend;

public class ValidatorCientista {
    
    // Função que verifica o nome: 
    public boolean validaNome(String nomeCientista)
    { 
        // Caso esteja vazio: 
        if(nomeCientista.trim().isEmpty()) return true; 

        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica o email: 
    public boolean validaEmail(String emailCientista)
    {
        // Caso o email esteja errado:  
        if(!emailCientista.endsWith("@gmail.com")) return true; 
        
        // Caso o email não esteja errado: 
        else return false; 
    }

    // Função que verifica a password: 
    public boolean validaPassword(String passwordCientista)
    {
        // Caso esteja vazio: 
        if(passwordCientista.trim().isEmpty()) return true; 
        
        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica a profissão: 
    public boolean validaProfissao(String profissaoCientista)
    {
        // Caso esteja vazio: 
        if(profissaoCientista.trim().isEmpty()) return true;  
        
        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica a especialidade: 
    public boolean validaEspecialidade(String especialidadeCientista)
    {
        // Caso esteja vazio: 
        if(especialidadeCientista.trim().isEmpty()) return true; 
        
        // Caso não esteja vazio: 
        else return false; 
    }
}