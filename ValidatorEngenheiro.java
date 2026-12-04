package backend;

public class ValidatorEngenheiro{

    // Função que verifica o nome: 
    public boolean validaNome(String nomeEngenheiro)
    { 
        // Caso esteja vazio: 
        if(nomeEngenheiro.trim().isEmpty()) return true; 

        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica o email: 
    public boolean validaEmail(String emailEngenheiro)
    {
        // Caso o email esteja errado:  
        if(!emailEngenheiro.endsWith("@gmail.com")) return true; 
        
        // Caso o email não esteja errado: 
        else return false; 
    }

    // Função que verifica a password: 
    public boolean validaPassword(String passwordEngenheiro)
    {
        // Caso esteja vazio: 
        if(passwordEngenheiro.trim().isEmpty()) return true; 
        
        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica a profissão: 
    public boolean validaProfissao(String profissaoEngenheiro)
    {
        // Caso esteja vazio: 
        if(profissaoEngenheiro.trim().isEmpty()) return true;  
        
        // Caso não esteja vazio: 
        else return false; 
    }

    // Função que verifica a especialidade: 
    public boolean validaEspecialidade(String especialidadeEngenheiro)
    {
        // Caso esteja vazio: 
        if(especialidadeEngenheiro.trim().isEmpty()) return true; 
        
        // Caso não esteja vazio: 
        else return false; 
    }
}