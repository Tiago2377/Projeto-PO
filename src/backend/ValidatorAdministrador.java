package backend;

public class ValidatorAdministrador {

    // Função que verifica o nome: 
    public boolean validaNome(String nomeAdministrador)
    { 
        // Caso esteja vazio: 
        if(nomeAdministrador.trim().isEmpty()) return true; 

        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica o email: 
    public boolean validaEmail(String emailAdministrador)
    {
        // Caso o email esteja errado:  
        if(!emailAdministrador.endsWith("@gmail.com")) return true; 
        
        // Caso o email não esteja errado: 
        else return false; 
    }

    // Função que verifica a password: 
    public boolean validaPassword(String passwordAdministrador)
    {
        // Caso esteja vazio: 
        if(passwordAdministrador.trim().isEmpty()) return true; 
        
        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica a profissão: 
    public boolean validaProfissao(String profissaoAdministrador)
    {
        // Caso esteja vazio: 
        if(profissaoAdministrador.trim().isEmpty()) return true;  
        
        // Caso não esteja vazio: 
        else return false; 
    }
<<<<<<< HEAD

    // Função que valida a existência do Engenheiro no sistema: 
    public boolean validaExistencia(Administrador administrador, String email, String password)
    {

        // Caso o email e a password sejam válidos: 
        if(administrador.getEmailSupervisor().equals(email) && administrador.getPasswordSupervisor().equals(password))
        {
            return true; 
        } 

        // Caso o email ou a password ou ambos sejam inválidos: 
        else return false; 
    }
=======
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
}
