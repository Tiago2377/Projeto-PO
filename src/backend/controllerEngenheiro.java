package backend;

class Engenheiro extends Habitante{

    private String especialidadeEngenheiro;

    public Engenheiro(String nomeEngenheiro, String emailEngenheiro, String passwordEngenheiro, String profissaoEngenheiro, 
    String especialidadeEngenheiro) 
    {
        super(nomeEngenheiro, emailEngenheiro, passwordEngenheiro, profissaoEngenheiro);
        this.especialidadeEngenheiro = especialidadeEngenheiro;
    }

    public String getEspecialidadeEngenheiro()
    {
        return especialidadeEngenheiro;
    }

    public void setEspecialidadeEngenheiro(String newEspecialidadeTecnica) 
    {
        this.especialidadeEngenheiro = newEspecialidadeTecnica; 
    }

    @Override
    public String toString() 
    {
        return "\nNome: " + getNomeHabitante() + "; Profissao: " + getProfissaoHabitante() + "; Especialidade: " + especialidadeEngenheiro + ".\n";
    }
}

public class controllerEngenheiro{
    
}