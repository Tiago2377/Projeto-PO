package backend;

import java.util.ArrayList;

public class Equipa {

    // Declaração de Variáveis: 
    private final int idEquipa;
    private String nomeEquipa;
    private Gestor supervisorEquipa;
    private ArrayList<Habitante> membrosEquipa;

    private static int contadorId = 1;

    // Construtor: 
    public Equipa(String nomeEquipa, Gestor supervisorEquipa) 
    {
        this.idEquipa = contadorId++;
        this.nomeEquipa = nomeEquipa;
        this.supervisorEquipa = supervisorEquipa;
        this.membrosEquipa = new ArrayList<>();
    }

    public boolean adicionarMembro(Gestor utilizador, Habitante habitante) 
    {
        if (utilizador == null || !utilizador.equals(this.supervisorEquipa)) 
        {
            return false;
        }

        if (habitante != null && !membrosEquipa.contains(habitante)) 
        {
            membrosEquipa.add(habitante);
            return true;
        }

        return false;
    }

    public boolean removerMembro(Gestor utilizador, Habitante habitante) 
    {
        if (utilizador == null || !utilizador.equals(this.supervisorEquipa)) 
        {
            return false;
        }

        if (habitante != null && membrosEquipa.contains(habitante)) 
        {
            membrosEquipa.remove(habitante);
            return true;
        }

        return false;
    }

    public int getIdEquipa() 
    {
        return idEquipa;
    }

    public String getNomeEquipa() 
    {
        return nomeEquipa;
    }

    public void setNomeEquipa(String nomeEquipa) 
    {
        if (nomeEquipa != null && !nomeEquipa.trim().isEmpty())
        {
            this.nomeEquipa = nomeEquipa;
        }
    }

    public Gestor getSupervisorEquipa() 
    {
        return supervisorEquipa;
    }

    public void setSupervisorEquipa(Gestor supervisorEquipa) 
    {
        if (supervisorEquipa != null) 
        {
            this.supervisorEquipa = supervisorEquipa;
        }
    }

    public ArrayList<Habitante> getMembrosEquipa() 
    {
        return membrosEquipa;
    }

}
