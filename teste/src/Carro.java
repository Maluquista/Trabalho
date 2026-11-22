public class Carro {

    private String modelo = "";
    private int numero = 0;
    private int potencia = 0;
    private int ano = 0;

    public Carro() {
        modelo = "";
        numero = 0;
        potencia = 0;
        ano = 0;
    }

    public Carro(String modeloset, int numeroset, int potenciaset, int anoset) {
        modelo = modeloset;
        numero = numeroset;
        potencia = potenciaset;
        ano = anoset;
    }

    public void setModelo(String modeloset) {
        modelo = modeloset;
    }

    public void setNumero(int numeroset) {
        numero = numeroset;
    }

    public void setPotencia(int potenciaset) {
        potencia = potenciaset;
    }

    public void setAno(int anoset) {
        ano = anoset;
    }

    public String getModelo() {
        return modelo;
    }

    public int getNumero() {
        return numero;
    }

    public int getPotencia() {
        return potencia;
    }

    public int getAno() {
        return ano;
    }


    public String toString() {
        return "\nModelo: " + getModelo() +
                "\nNúmero: " + getNumero() +
                "\nPotência: " + getPotencia() +
                "\nAno: " + getAno();
    }
}
