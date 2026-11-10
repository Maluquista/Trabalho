public class Piloto extends Funcionario {

    private int numero;
    private String peso;
 
public Piloto(String nome, int idade, double salario, int numero, String peso) {
        this.numero = 0;
        this.peso = "";
    }
    
public Piloto (int numero, String peso) {
    this.numero = numero;
    this.peso = peso;
}



public void setNumero (int numero) {
    this.numero = numero;
}
public void setPeso (String peso) {
    this.peso = peso;
}
    


public int getNumero() {return numero;}
public String getPeso() {return peso;}



public String toString() {
    return super.toString() 
        + "Numero: " + getNumero() 
        + "\nPeso: " + getPeso();
}
}    
