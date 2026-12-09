package backend;

import java.util.ArrayList;

public class ValidatorEquipa {

    //Valida se o nome da equipa 
<<<<<<< HEAD
    public boolean validarNomeEquipa(String nomeEquipa, ArrayList<Equipa> equipas)
    {
        if (nomeEquipa == null || nomeEquipa.trim().isEmpty()) 
        {
            return false;
        }

        if (equipas != null) 
        {
            for (Equipa e : equipas) 
            {
                if (e.getNomeEquipa().equalsIgnoreCase(nomeEquipa.trim())) 
                {
=======
    public boolean validarNomeEquipa(String nomeEquipa, ArrayList<Equipa> equipas) {
        if (nomeEquipa == null || nomeEquipa.trim().isEmpty()) {
            return false;
        }

        if (equipas != null) {
            for (Equipa e : equipas) {
                if (e.getNomeEquipa().equalsIgnoreCase(nomeEquipa.trim())) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
                    return false;
                }
            }
        }
<<<<<<< HEAD

=======
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        return true;
    }

    //Valida se o Gestor existe e é o supervisor responsável por esta equipa
<<<<<<< HEAD
    public boolean validarPermissaoEquipa(Gestor gestor, Equipa equipa) 
    {
        if (gestor == null || equipa == null) 
        {
            return false;
        }

=======
    public boolean validarPermissaoEquipa(Gestor gestor, Equipa equipa) {
        if (gestor == null || equipa == null) {
            return false;
        }
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        return gestor.equals(equipa.getSupervisorEquipa());
    }

    // 3. Valida se um habitante pode ser adicionado à equipa pelo Gestor
<<<<<<< HEAD
    public boolean validarAdicionarMembro(Gestor gestor, Equipa equipa, Habitante habitante) 
    {
        if (!validarPermissaoEquipa(gestor, equipa)) 
        {
            return false;
        }

        if (habitante == null) 
        {
            return false;
        }

=======
    public boolean validarAdicionarMembro(Gestor gestor, Equipa equipa, Habitante habitante) {
        if (!validarPermissaoEquipa(gestor, equipa)) {
            return false;
        }
        if (habitante == null) {
            return false;
        }
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        return !equipa.getMembrosEquipa().contains(habitante);
    }

    // 4. Método geral para validar a criação de uma nova Equipa
<<<<<<< HEAD
    public boolean validarEquipa(String nomeEquipa, Gestor gestor, ArrayList<Equipa> equipas) 
    {
=======
    public boolean validarEquipa(String nomeEquipa, Gestor gestor, ArrayList<Equipa> equipas) {
>>>>>>> 3ceda605368dafddcf7236b7d2c4aeaf3aa8f96c
        return validarNomeEquipa(nomeEquipa, equipas) && gestor != null;
    }
}