package backend;

// import java.util.ArrayList; 

class Missao{
    // private final int idMissao; -> tenho de usar aqui a class sistema que vai me ajudar a colocar um id único para cada Habitante. Pois essa class vai possuir uma variável static. 
    private String designacaoMissao; 
    private String objetivoMissao; 
    private String estadoMissao; 
    // private ArrayList<Descoberta> descobertasMissao; -> tenho de perceber como vou implementar isto.

    // Construtor: 
    public Missao(String designacaoMissao, String objetivoMissao, String estadoMissao)
    {
        this.designacaoMissao = designacaoMissao; 
        this.objetivoMissao = objetivoMissao; 
        this.estadoMissao = estadoMissao; 
    }

    // Funções get() e set():

    public String getDesignacaoMissao()
    {
        return designacaoMissao; 
    }

    public void setDesignacaoMissao(String newDesignacao)
    {
        this.designacaoMissao = newDesignacao; 
    }

    public String getObjetivoMissao()
    {
        return objetivoMissao; 
    }

    public void setObjetivoMissao(String newObjetivo)
    {
        this.objetivoMissao = newObjetivo; 
    }

    public String getEstadoMissao()
    {
        return estadoMissao; 
    }

    public void setEstadoMissao(String newEstado)
    {
        this.estadoMissao = newEstado; 
    }

    public String toString()
    {
        return "\nDesignacao da Missao: " + designacaoMissao + "; Objetivo Missao: " + objetivoMissao + "; Estado Missao: " + estadoMissao + ".\n";
    }
}

public class controllerMissao {
    
}
