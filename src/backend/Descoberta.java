package backend;

public class Descoberta {

    // Declaração de Variáveis: 
    private final int idDescoberta;
    private String tipoDescoberta;
    private String descricaoDescoberta;
    private String dataDescoberta;
    private Habitante responsavelDescoberta;
    private Missao missaoAssociada;

    private static int contadorID = 1;

    // Construtor: 
    public Descoberta(int idDescoberta, String tipoDescoberta, String descricaoDescoberta, String dataDescoberta, Habitante responsavelDescoberta , Missao missaoAssociada)
    {
            this.idDescoberta = contadorID++;
            this.tipoDescoberta = tipoDescoberta;
            this.descricaoDescoberta = descricaoDescoberta;
            this.dataDescoberta = dataDescoberta;
            this.responsavelDescoberta = responsavelDescoberta;
            this.missaoAssociada = missaoAssociada;
    }

    public int getIdDescoberta() 
    {
        return idDescoberta;
    }

    public String getTipoDescoberta() 
    {
        return tipoDescoberta;
    }

    public void setTipoDescoberta(String tipoDescoberta) 
    {
        if(tipoDescoberta == null)
        {
            this.tipoDescoberta = "SEM DADOS";
        }

        else
        {
            this.tipoDescoberta = tipoDescoberta;
        }
    }

    public String getDescricaoDescoberta() 
    {
        return descricaoDescoberta;
    }

    public void setDescricaoDescoberta(String descricaoDescoberta) 
    {
        if(descricaoDescoberta == null)
        {
            this.descricaoDescoberta = "SEM DADOS";
        }

        else
        {
            this.descricaoDescoberta = descricaoDescoberta;
        }
    }

    public String getDataDescoberta() 
    {
        return dataDescoberta;
    }

    public void setDataDescoberta(String dataDescoberta) 
    {
        if(dataDescoberta == null)
        {
            this.dataDescoberta = "SEM DADOS";
        }

        else
        {
            this.dataDescoberta = dataDescoberta;
        }
    }

    public Habitante getResponsavelDescoberta() 
    {
        return responsavelDescoberta;
    }

    public void setResponsavelDescoberta(Habitante responsavelDescoberta) 
    {
        this.responsavelDescoberta = responsavelDescoberta;
    }

    public Missao getMissaoAssociada() 
    {
        return missaoAssociada;
    }

    public void setMissaoAssociada(Missao missaoAssociada)
    {
        this.missaoAssociada = missaoAssociada;
    }

    @Override 
    public String toString()
    {
        return "\n idDecoberta: " + idDescoberta + "\t Tipo: " + tipoDescoberta + "\t Descricao: " + descricaoDescoberta +
        "\t Data: " + dataDescoberta + "\t Responsavel: " + responsavelDescoberta + "\t Missao: " + missaoAssociada + ".\n";
    }

}