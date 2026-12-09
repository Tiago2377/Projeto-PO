package backend;

public class Supervisor {
    
    // Declaração de Variáveis: 
    private String nomeSupervisor; 
    private String emailSupervisor; 
    private String passwordSupervisor; 
    private String profissaoSupervisor; 

    // Construtor:
    public Supervisor(String nomeSupervisor, String emailSupervisor, String passwordSupervisor, String profissaoSupervisor)
    {
        this.nomeSupervisor = nomeSupervisor; 
        this.emailSupervisor = emailSupervisor; 
        this.passwordSupervisor = passwordSupervisor; 
        this.profissaoSupervisor = profissaoSupervisor; 
    }

    // Funções get() e set():

    public String getNomeSupervisor()
    {
        return nomeSupervisor; 
    }

    public void setNomeSupervisor(String newNome)
    {
        this.nomeSupervisor = newNome; 
    }

    public String getEmailSupervisor()
    {
        return emailSupervisor; 
    }

    public void setEmailSupervisor(String newEmail)
    {
        this.emailSupervisor = newEmail; 
    }

    public String getPasswordSupervisor()
    {
        return passwordSupervisor; 
    }

    public void setPasswordSupervisor(String newPassword)
    {
        this.passwordSupervisor = newPassword; 
    }

    public String getProfissaoSupervisor()
    {
        return profissaoSupervisor; 
    }

    public void setProfissaoSupervisor(String newProfissao)
    {
        this.profissaoSupervisor = newProfissao; 
    }
}
