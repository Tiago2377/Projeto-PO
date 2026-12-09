package backend;

// import java.util.ArrayList; 

<<<<<<< HEAD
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
=======
public class Missao {
    // private final int idMissao; -> tenho de usar aqui a class sistema que vai me
    // ajudar a colocar um id único para cada Habitante. Pois essa class vai possuir
    // uma variável static.
    private final int idMissao; // dei add a isto ve se fica bem assim
    private String designacaoMissao;
    private String objetivoMissao;
    private String estadoMissao;
    // private ArrayList<Descoberta> descobertasMissao; -> tenho de perceber como
    // vou implementar isto.

    private static int contadorIDMissao = 1;

    // Construtor:
    public Missao(String designacaoMissao, String objetivoMissao, String estadoMissao) {
        this.idMissao = contadorIDMissao++;
        this.designacaoMissao = designacaoMissao;
        this.objetivoMissao = objetivoMissao;
        this.estadoMissao = estadoMissao;
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
    }

    // Funções get() e set():

<<<<<<< HEAD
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
=======
    public int getIdMissao(){
        return idMissao;
    }
    public String getDesignacaoMissao() {
        return designacaoMissao;
    }

    public void setDesignacaoMissao(String newDesignacao) {
        this.designacaoMissao = newDesignacao;
    }

    public String getObjetivoMissao() {
        return objetivoMissao;
    }

    public void setObjetivoMissao(String newObjetivo) {
        this.objetivoMissao = newObjetivo;
    }

    public String getEstadoMissao() {
        return estadoMissao;
    }

    public void setEstadoMissao(String newEstado) {
        this.estadoMissao = newEstado;
    }

    public String toString() {
        return "\nDesignacao da Missao: " + designacaoMissao + "; Objetivo Missao: " + objetivoMissao
                + "; Estado Missao: " + estadoMissao + ".\n";
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
    }
}
