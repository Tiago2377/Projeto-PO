package backend;

// import java.util.ArrayList; 

public class Missao{

    // Declaração de Variáveis: 
    private final int idMissao; 
    private String designacaoMissao; 
    private String objetivoMissao; 
    private String estadoMissao; 

    private static int contadorIDMissao = 1;

    // Construtor: 
    public Missao(String designacaoMissao, String objetivoMissao, String estadoMissao)
    {
        this.idMissao = contadorIDMissao++;
        this.designacaoMissao = designacaoMissao; 
        this.objetivoMissao = objetivoMissao; 
        this.estadoMissao = estadoMissao; 
    }

    // Funções get() e set():

    public int getIdMissao()
    {
        return idMissao;
    }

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
