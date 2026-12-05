package backend;

public class Gestor extends Supervisor{
    
    // Construtor: 
    public Gestor(String nomeGestor, String emailGestor, String passwordGestor, String profissaoGestor)
    {
        super(nomeGestor, emailGestor, passwordGestor, profissaoGestor); 
    }

    public String toString()
    {
        return "\nNome do Gestor: " + getNomeSupervisor() + "Profissao do Gestor: " + getProfissaoSupervisor() + ".\n"; 
    }
}
