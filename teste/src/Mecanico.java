public class Mecanico extends Funcionario{

    private String especialidade = "";

    public Mecanico(){
        super();
        especialidade = "";
    }

    public Mecanico(String nomeset, int idadeset, double salarioset, String especialidadeset){
        super(nomeset, idadeset, salarioset);
        especialidade = especialidadeset;
    }
    public void setEspecialidade(String especialidadeset) {especialidade = especialidadeset;}

    public String getEspecialidade(){return especialidade;}

    public String toString(){
        return super.toString() +
                "\nEspecialidade: " + getEspecialidade();
    }
}
