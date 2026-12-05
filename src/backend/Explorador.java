package backend;

public class Explorador extends Habitante{
    
    // Construtor:  
    public Explorador(String nomeExplorador, String emailExplorador, String passwordExplorador, String profissaoExplorador)
    {
        super(nomeExplorador, emailExplorador, passwordExplorador, profissaoExplorador); 
    }

    
    
    @Override
    public String toString()
    {
        return "\nNome do Explorador: " + getNomeHabitante() + "; Profissao: " + getProfissaoHabitante() + ".\n"; 
    }
}
