package backend;

import java.util.ArrayList;

public class ValidatorEquipa {

    //Valida se o nome da equipa 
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
                    return false;
                }
            }
        }

        return true;
    }

    //Valida se o Gestor existe e é o supervisor responsável por esta equipa
    public boolean validarPermissaoEquipa(Gestor gestor, Equipa equipa) 
    {
        if (gestor == null || equipa == null) 
        {
            return false;
        }

        return gestor.equals(equipa.getSupervisorEquipa());
    }

    // 3. Valida se um habitante pode ser adicionado à equipa pelo Gestor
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

        return !equipa.getMembrosEquipa().contains(habitante);
    }

    // 4. Método geral para validar a criação de uma nova Equipa
    public boolean validarEquipa(String nomeEquipa, Gestor gestor, ArrayList<Equipa> equipas) 
    {
        return validarNomeEquipa(nomeEquipa, equipas) && gestor != null;
    }
}