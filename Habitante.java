package backend; 

public class Habitante{
    // private final int idHabitante; -> tenho de usar aqui a class sistema que vai me ajudar a colocar um id único para cada Habitante. Pois essa class vai possuir uma variável static.  
    private String nomeHabitante; 
    private String emailHabitante; 
    private String passwordHabitante; 
    private String profissaoHabitante;

    // Construtor: 
    public Habitante(String nomeHabitante, String emailHabitante, String passwordHabitante, String profissaoHabitante)
    {
        this.nomeHabitante = nomeHabitante; 
        this.emailHabitante = emailHabitante; 
        this.passwordHabitante = passwordHabitante; 
        this.profissaoHabitante = profissaoHabitante; 
    }

    // Funções get() e set(): 

    public String getNomeHabitante()
    {
        return nomeHabitante; 
    }

    public void setNomeHabitante(String newNome)
    {
        this.nomeHabitante = newNome; 
    }

    public String getEmailHabitante()
    {
        return emailHabitante; 
    }

    public void setEmailHabitante(String newEmail)
    {
        this.emailHabitante = newEmail; 
    }

    public String getPasswordHabitante()
    {
        return passwordHabitante; 
    }

    public void setPasswordHabitante(String newPassword)
    {
        this.passwordHabitante = newPassword; 
    }

    public String getProfissaoHabitante()
    {
        return profissaoHabitante; 
    }

    public void setProfissaoHabitante(String newProfissao)
    {
        this.profissaoHabitante = newProfissao; 
    }

}
