package backend;

public class Cientista extends Habitante{

    private String areaCientista;

    // Construtor: 
    public Cientista(String nomeCientista, String emailCientista, String passwordCientista, String profissaoCientista, 
    String areaCientista) 
    {
        super(nomeCientista, emailCientista, passwordCientista, profissaoCientista);
        this.areaCientista = areaCientista;
    }
    
    // Funções get() e set(): 
    
    public String getAreaCientista()
    {
        return areaCientista;
    }

    public void setAreaCientista(String newAreaCientista) 
    {
        this.areaCientista = newAreaCientista; 
    }

    @Override
    public String toString() 
    {
        return "\nNome: " + getNomeHabitante() + "; Profissao: " + getProfissaoHabitante() + "; Area: " + areaCientista + ".\n";
    }
    
}
