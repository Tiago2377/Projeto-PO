package backend;

public class Engenheiro extends Habitante {

    private String especialidadeTecnica;

    public Engenheiro(int id, String nomeCompleto, String email, String password, Colonia colonia, String especialidadeTecnica) {
        super(id, nomeCompleto, email, password, "Engenheiro", colonia);
        this.especialidadeTecnica = especialidadeTecnica;
    }

    public String getEspecialidadeTecnica() {
        return especialidadeTecnica;
    }

    public void setEspecialidadeTecnica(String especialidadeTecnica) {
        if (especialidadeTecnica != null && !especialidadeTecnica.trim().isEmpty()) {
            this.especialidadeTecnica = especialidadeTecnica;
        }
    }

    @Override
    public String toString() {
        return super.toString() + " | Especialidade Técnica: " + especialidadeTecnica;
    }
}