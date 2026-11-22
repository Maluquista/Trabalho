public class Funcionario {

    private String nome = "";
    private int idade = 0;
    private double salario = 0;

    public Funcionario() {
        nome = "";
        idade = 0;
        salario = 0;
    }

    public Funcionario(String nomeset, int idadeset, double salarioset) {
        nome = nomeset;
        idade = idadeset;
        salario = salarioset;
    }

    public void setNome(String nomeset) {
        nome = nomeset;
    }

    public void setIdade(int idadeset) {
        idade = idadeset;
    }

    public void setSalario(double salarioset) {
        salario = salarioset;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public double getSalario() {
        return salario;
    }

    public String toString() {

        return "\nNome: " + getNome() +
                "\nIdade: " + getIdade() +
                "\nSalário: " + getSalario();
    }
}
