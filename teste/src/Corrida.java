public class Corrida {

    private String nome;
    private String local;
    private String data;
    private int posicao;
    private double despesas;
 
public Corrida() {
        nome = "";
        local = "";
        data = "";
        posicao = 0;
        despesas = 0;
    }
    
public Corrida (String nome, String local, String data, int posicao, double despesas) {
    this.nome = nome;
    this.local = local;
    this.data = data;
    this.posicao = posicao;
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
public void setPosicao (int posicao) {
    this.posicao = posicao;
}
public void setDespesas (double despesas) {
    this.despesas = despesas;
}
    


public String getNome() {return nome;}
public String getLocal() {return local;}
public String getData() {return data;}
public int getPosicao() {return posicao;}
public double getDespesas() {return despesas;}

}
