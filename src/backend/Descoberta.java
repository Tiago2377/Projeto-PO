package backend;

public class Descoberta {
<<<<<<< HEAD

    // Declaração de Variáveis: 
=======
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
    private final int idDescoberta;
    private String tipoDescoberta;
    private String descricaoDescoberta;
    private String dataDescoberta;
    private Habitante responsavelDescoberta;
    private Missao missaoAssociada;

    private static int contadorID = 1;

<<<<<<< HEAD
    // Construtor: 
    public Descoberta(int idDescoberta, String tipoDescoberta, String descricaoDescoberta, String dataDescoberta, Habitante responsavelDescoberta , Missao missaoAssociada)
    {
=======
    public Descoberta(int idDescoberta, String tipoDescoberta, String descricaoDescoberta, String dataDescoberta, Habitante responsavelDescoberta , Missao missaoAssociada){
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            this.idDescoberta = contadorID++;
            this.tipoDescoberta = tipoDescoberta;
            this.descricaoDescoberta = descricaoDescoberta;
            this.dataDescoberta = dataDescoberta;
            this.responsavelDescoberta = responsavelDescoberta;
            this.missaoAssociada = missaoAssociada;
    }

<<<<<<< HEAD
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
=======
    public int getIdDescoberta() {
        return idDescoberta;
    }

    public String getTipoDescoberta() {
        return tipoDescoberta;
    }

    public void setTipoDescoberta(String tipoDescoberta) {
        if(tipoDescoberta == null){
            this.tipoDescoberta = "SEM DADOS";
        }
        else{
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            this.tipoDescoberta = tipoDescoberta;
        }
    }

<<<<<<< HEAD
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
=======
    public String getDescricaoDescoberta() {
        return descricaoDescoberta;
    }

    public void setDescricaoDescoberta(String descricaoDescoberta) {
        if(descricaoDescoberta == null){
            this.descricaoDescoberta = "SEM DADOS";
        }
        else{
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            this.descricaoDescoberta = descricaoDescoberta;
        }
    }

<<<<<<< HEAD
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
=======
    public String getDataDescoberta() {
        return dataDescoberta;
    }

    public void setDataDescoberta(String dataDescoberta) {
        if(dataDescoberta == null){
            this.dataDescoberta = "SEM DADOS";
        }
        else{
            this.dataDescoberta = dataDescoberta;
        }
    }
    public Habitante getResponsavelDescoberta() {
        return responsavelDescoberta;
    }

    public void setResponsavelDescoberta(Habitante responsavelDescoberta) {
        this.responsavelDescoberta = responsavelDescoberta;
    }

    public Missao getMissaoAssociada() {
        return missaoAssociada;
    }

    public void setMissaoAssociada(Missao missaoAssociada) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        this.missaoAssociada = missaoAssociada;
    }

    @Override 
<<<<<<< HEAD
    public String toString()
    {
        return "\n idDecoberta: " + idDescoberta + "\t Tipo: " + tipoDescoberta + "\t Descricao: " + descricaoDescoberta +
        "\t Data: " + dataDescoberta + "\t Responsavel: " + responsavelDescoberta + "\t Missao: " + missaoAssociada + ".\n";
    }

}
=======
    public String toString(){
        return "\n idDecoberta: " + idDescoberta + "\t Tipo: " + tipoDescoberta + "\t Descricao: " + descricaoDescoberta +
        "\t Data: " + dataDescoberta + "\t Responsavel: " + responsavelDescoberta + "\t Missao: " + missaoAssociada;
    }

}
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
