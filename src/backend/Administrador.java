package backend;

public class Administrador extends Supervisor{
    
    // Construtor: 
    public Administrador(String nomeAdministrador, String emailAdministrador, String passwordAdministrador, String profissaoAdministrador)
    {
        super(nomeAdministrador, emailAdministrador, passwordAdministrador, profissaoAdministrador); 
    }

    public String toString()
    {
        return "\nNome do Supervisor: " + getNomeSupervisor() + "; Profissao do Supervisor: " + getNomeSupervisor() + ".\n"; 
    }
}
