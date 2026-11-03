public class Engenheiro extends Funcionario {

    private String area;
    private String experiencia;
 
public Engenheiro(String nome, int idade, double salario, String area, String experiencia) {
        this.area = "";
        this.experiencia = "";
    }
    
public Engenheiro (String area, String experiencia) {
    this.area = area;
    this.experiencia = experiencia;
}



public void setArea (String area) {
    this.area = area;
}
public void setExperiencia (String experiencia) {
    this.experiencia = experiencia;
}
    


public String getArea() {return area;}
public String getExperiencia() {return experiencia;}



public String toString() {
    return super.toString() 
        + "Numero: " + getArea()
        + "\nPeso: " + getExperiencia();
}
}    
