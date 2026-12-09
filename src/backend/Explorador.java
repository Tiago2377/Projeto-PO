package backend;

public class Explorador extends Habitante{
    
    // Construtor:  
    public Explorador(String nomeExplorador, String emailExplorador, String passwordExplorador, String profissaoExplorador)
    {
        super(nomeExplorador, emailExplorador, passwordExplorador, profissaoExplorador); 
    }
<<<<<<< HEAD
=======

    
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
    
    @Override
    public String toString()
    {
        return "\nNome do Explorador: " + getNomeHabitante() + "; Profissao: " + getProfissaoHabitante() + ".\n"; 
    }
}
