public class Piloto extends Funcionario {

    private String numero;
    private String peso;
 
public Piloto() {
        numero = "";
        peso = "";
    }
    
public Piloto (String numero, String peso) {
    this.numero = numero;
    this.peso = peso;
}



public void setNumero (String numero) {
    this.numero = numero;
}
public void setPeso (String peso) {
    this.peso = peso;
}
    


public String getNumero() {return numero;}
public String getPeso() {return peso;}



public String toString() {
    return "Numero: " + getNumero() +
            "\nPeso: " + getPeso();
}
}    
