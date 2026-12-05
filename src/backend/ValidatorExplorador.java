package backend;

public class ValidatorExplorador {
<<<<<<< HEAD

=======
    
>>>>>>> 5f5750b2d8b8de7862e9ce1fd5535f1acfac7334
    // Função que verifica o nome: 
    public boolean validaNome(String nomeExplorador)
    { 
        // Caso esteja vazio: 
        if(nomeExplorador.trim().isEmpty()) return true; 

        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica o email: 
    public boolean validaEmail(String emailExplorador)
    {
        // Caso o email esteja errado:  
        if(!emailExplorador.endsWith("@gmail.com")) return true; 
        
        // Caso o email não esteja errado: 
        else return false; 
    }

    // Função que verifica a password: 
    public boolean validaPassword(String passwordExplorador)
    {
        // Caso esteja vazio: 
        if(passwordExplorador.trim().isEmpty()) return true; 
        
        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica a profissão: 
    public boolean validaProfissao(String profissaoExplorador)
    {
        // Caso esteja vazio: 
        if(profissaoExplorador.trim().isEmpty()) return true;  
        
        // Caso não esteja vazio: 
        else return false; 
    }
}
