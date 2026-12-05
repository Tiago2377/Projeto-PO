package backend;

public class ValidatorGestor {

    // Função que verifica o nome: 
    public boolean validaNome(String nomeGestor)
    { 
        // Caso esteja vazio: 
        if(nomeGestor.trim().isEmpty()) return true; 

        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica o email: 
    public boolean validaEmail(String emailGestor)
    {
        // Caso o email esteja errado:  
        if(!emailGestor.endsWith("@gmail.com")) return true; 
        
        // Caso o email não esteja errado: 
        else return false; 
    }

    // Função que verifica a password: 
    public boolean validaPassword(String passwordGestor)
    {
        // Caso esteja vazio: 
        if(passwordGestor.trim().isEmpty()) return true; 
        
        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica a profissão: 
    public boolean validaProfissao(String profissaoGestor)
    {
        // Caso esteja vazio: 
        if(profissaoGestor.trim().isEmpty()) return true;  
        
        // Caso não esteja vazio: 
        else return false; 
    }
}
