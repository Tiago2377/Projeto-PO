package backend;

import java.util.ArrayList;

public class ValidatorExplorador {
    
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

    // Função que valida a existência do Engenheiro no sistema: 
    public boolean validaExistencia(ArrayList<Explorador> exploradores, String email, String password)
    {
        // Vai percorrer a lista de engenheiros: 
        for(int i = 0; i<exploradores.size(); i++)
        {
            // Caso o email e a password sejam válidos: 
            if(exploradores.get(i).getEmailHabitante().equals(email) && exploradores.get(i).getPasswordHabitante().equals(password))
            {
                return true; 
            } 
        }

        // Caso o email ou a password ou ambos sejam inválidos: 
        return false; 
    }
}
