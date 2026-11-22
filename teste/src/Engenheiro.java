public class Engenheiro extends Funcionario {

    private String area;
    private String experiencia;

    public Engenheiro() {
        super();
        this.area = "";
        this.experiencia = "";
    }

    public Engenheiro(String nome, int idade, double salario, String area, String experiencia) {
        super(nome, idade, salario);
        this.area = area;
        this.experiencia = experiencia;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public void setExperiencia(String experiencia) {
        this.experiencia = experiencia;
    }


    public String getArea() {
        return area;
    }

    public String getExperiencia() {
        return experiencia;
    }


    public String toString() {
        return super.toString()
                + "\nÁrea: " + getArea()
                + "\nExperiência: " + getExperiencia();
    }
}    
