package backend;

import java.util.ArrayList;

public class Equipa {

<<<<<<< HEAD
    // Declaração de Variáveis: 
=======
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
    private final int idEquipa;
    private String nomeEquipa;
    private Gestor supervisorEquipa;
    private ArrayList<Habitante> membrosEquipa;

    private static int contadorId = 1;

<<<<<<< HEAD
    // Construtor: 
    public Equipa(String nomeEquipa, Gestor supervisorEquipa) 
    {
=======
    public Equipa(String nomeEquipa, Gestor supervisorEquipa) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        this.idEquipa = contadorId++;
        this.nomeEquipa = nomeEquipa;
        this.supervisorEquipa = supervisorEquipa;
        this.membrosEquipa = new ArrayList<>();
    }

<<<<<<< HEAD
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
=======
    public boolean adicionarMembro(Gestor utilizador, Habitante habitante) {
        if (utilizador == null || !utilizador.equals(this.supervisorEquipa)) {
            return false;
        }

        if (habitante != null && !membrosEquipa.contains(habitante)) {
            membrosEquipa.add(habitante);
            return true;
        }
        return false;
    }

    public boolean removerMembro(Gestor utilizador, Habitante habitante) {
        if (utilizador == null || !utilizador.equals(this.supervisorEquipa)) {
            return false;
        }

        if (habitante != null && membrosEquipa.contains(habitante)) {
            membrosEquipa.remove(habitante);
            return true;
        }
        return false;
    }

    public int getIdEquipa() {
        return idEquipa;
    }

    public String getNomeEquipa() {
        return nomeEquipa;
    }

    public void setNomeEquipa(String nomeEquipa) {
        if (nomeEquipa != null && !nomeEquipa.trim().isEmpty()) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            this.nomeEquipa = nomeEquipa;
        }
    }

<<<<<<< HEAD
    public Gestor getSupervisorEquipa() 
    {
        return supervisorEquipa;
    }

    public void setSupervisorEquipa(Gestor supervisorEquipa) 
    {
        if (supervisorEquipa != null) 
        {
=======
    public Gestor getSupervisorEquipa() {
        return supervisorEquipa;
    }

    public void setSupervisorEquipa(Gestor supervisorEquipa) {
        if (supervisorEquipa != null) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
            this.supervisorEquipa = supervisorEquipa;
        }
    }

<<<<<<< HEAD
    public ArrayList<Habitante> getMembrosEquipa() 
    {
=======
    public ArrayList<Habitante> getMembrosEquipa() {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        return membrosEquipa;
    }

}
<<<<<<< HEAD
=======

>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
