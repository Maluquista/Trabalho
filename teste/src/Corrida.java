public class Corrida {

    private String nome;
    private String local;
    private String data;
    private double despesas;
 
public Corrida() {
        nome = "";
        local = "";
        data = "";
        despesas = 0;
    }
    
public Corrida (String nome, String local, String data, double despesas) {
    this.nome = nome;
    this.local = local;
    this.data = data;
    this.despesas = despesas;
}

public void setNome (String nome) {
    this.nome = nome;
}
public void setLocal (String local) {
    this.local = local;
}
public void setData (String data) {
    this.data = data;
}
public void setDespesas (double despesas) {
    this.despesas = despesas;
}
    


public String getNome() {return nome;}
public String getLocal() {return local;}
public String getData() {return data;}
public double getDespesas() {return despesas;}

}
