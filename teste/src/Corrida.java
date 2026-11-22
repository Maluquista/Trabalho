public class Corrida {

    private String nome;
    private String local;
    private String data;

    public Corrida() {
        nome = "";
        local = "";
        data = "";
    }

    public Corrida(String nome, String local, String data) {
        this.nome = nome;
        this.local = local;
        this.data = data;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getNome() {
        return nome;
    }

    public String getLocal() {
        return local;
    }

    public String getData() {
        return data;
    }

    public String toString() {
        return "\nNome da corrida: " + getNome() +
                "\nLocal: " + getLocal() +
                "\nData: " + getData();
    }
}
