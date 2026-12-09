package backend;

<<<<<<< HEAD
import java.util.ArrayList;

=======
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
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
<<<<<<< HEAD

    // Função que valida a existência do Engenheiro no sistema: 
    public boolean validaExistencia(ArrayList<Gestor> gestores, String email, String password)
    {
        // Vai percorrer a lista de engenheiros: 
        for(int i = 0; i<gestores.size(); i++)
        {
            // Caso o email e a password sejam válidos: 
            if(gestores.get(i).getEmailSupervisor().equals(email) && gestores.get(i).getPasswordSupervisor().equals(password))
            {
                return true; 
            } 
        }

        // Caso o email ou a password ou ambos sejam inválidos: 
        return false; 
    }
=======
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
}
