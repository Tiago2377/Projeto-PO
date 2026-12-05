package backend;

public class Explorador extends Habitante{
<<<<<<< HEAD
    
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
=======


    // Construtor:
    public Explorador(String nomeExplorador, String emailExplorador, String passwordExplorador, String profissaoExplorador)
    {
        super(nomeExplorador, emailExplorador, passwordExplorador, profissaoExplorador);
    }

    @Override
    public String toString()
    {
        return "\nNome: " + getNomeHabitante() + "; Profissao: " + getProfissaoHabitante() + ".\n";
    }

}
>>>>>>> 5f5750b2d8b8de7862e9ce1fd5535f1acfac7334
