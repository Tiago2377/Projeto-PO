package backend;

class Colonia{
    // private final int idColonia; -> -> tenho de usar aqui a class sistema que vai me ajudar a colocar um id único para cada Habitante. Pois essa class vai possuir uma variável static. 
    private String nomeColonia; 
    private String nomePlaneta; 

    // Construtor: 
    public Colonia(String nomeColonia, String nomePlaneta)
    {
        this.nomeColonia = nomeColonia; 
        this.nomePlaneta = nomePlaneta; 
    }

    // Funções get() e set(): 

    public String getNomeColonia()
    {
        return nomeColonia; 
    }

    public void setNomeColonia(String newNome)
    {
        this.nomeColonia = newNome; 
    }

    public String getNomePlaneta()
    {
        return nomePlaneta; 
    }

    public void setNomePlaneta(String newNome)
    {
        this.nomePlaneta = newNome; 
    }

    public String toString()
    {
        return "\nNome da Colónia: " + nomeColonia + "; Nome do Planeta: " + nomePlaneta + ".\n"; 
    }
}

public class controllerColonia {
   
}
