public class Piloto extends Funcionario {

    private int numero;
    private String peso;

    public Piloto(){
        super();
        numero = 0;
        peso = "";
    }

public Piloto(String nomeset, int idadeset, double salarioset, int numeroset, String pesoset) {
        super(nomeset,idadeset,salarioset);
        numero = numeroset;
        peso = pesoset;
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
        + "\nNúmero: " + getNumero()
        + "\nPeso: " + getPeso();
}
}    
