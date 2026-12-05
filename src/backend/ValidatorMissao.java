package backend;

public class ValidatorMissao {

    // Valida a designação da Missão: 
    public boolean validaDesignacaoMissao(String designacaoMissao)
    {
        if(designacaoMissao.trim().isEmpty()) return true; 

        else return false; 
    }

    // Valida o objetivo da Missão:
    public boolean validaObjetivoMissao(String objetivoMissao)
    {
        if(objetivoMissao.trim().isEmpty()) return true; 

        else return false; 
    }

    // Valida o Estado da Missão:
    public boolean validaEstadoMissao(String estadoMissao)
    {
        if(estadoMissao.trim().isEmpty()) return true; 

        else return false; 
    }
}
