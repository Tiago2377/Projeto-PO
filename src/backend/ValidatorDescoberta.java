package backend;

public class ValidatorDescoberta {

    public boolean validarTipo(String tipo) 
    {
        // Caso esteja vazio:
        if (tipo.trim().isEmpty())
            return true;

        // Caso não esteja vazio:
        else
            return false;
    }

    public boolean validarDescricao(String descricao) 
    {
        // Caso esteja vazio:
        if (descricao.trim().isEmpty())
            return true;

        // Caso não esteja vazio:
        else
            return false;
    }

    public boolean validarData(String data) 
    {
        // Caso esteja vazio:
        if (data.trim().isEmpty())
            return true;

        // Caso não esteja vazio:
        else
            return false;
    }

    public boolean validarMissao(Missao missao) 
    {
        if (missao == null) 
        {
            return false;
        }

        String estadoMissao = missao.getEstadoMissao();

        if (estadoMissao.equals("Planeada") || estadoMissao.equals("PLANEADA") || estadoMissao.equals("planeada")) 
        {
            return false;
        }
        
        else 
        {
            return true;
        }
    }

    public boolean validarResponsavel(Habitante responsavel, Missao missao) 
    {
        if (responsavel == null || missao == null) 
        {
            return false;
        } 
        
        else 
        {
            return true;
        }
    }
}