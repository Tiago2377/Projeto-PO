package backend;

import java.util.ArrayList;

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
    public boolean validaArea(String especialidadeCientista)
    {
        // Caso esteja vazio: 
        if(especialidadeCientista.trim().isEmpty()) return true; 
        
        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que valida a existência do Engenheiro no sistema: 
    public boolean validaExistencia(ArrayList<Cientista> cientistas, String email, String password)
    {
        // Vai percorrer a lista de engenheiros: 
        for(int i = 0; i<cientistas.size(); i++)
        {
            // Caso o email e a password sejam válidos: 
            if(cientistas.get(i).getEmailHabitante().equals(email) && cientistas.get(i).getPasswordHabitante().equals(password))
            {
                return true; 
            } 
        }

        // Caso o email ou a password ou ambos sejam inválidos: 
        return false; 
    }
}