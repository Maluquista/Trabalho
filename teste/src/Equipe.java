import java.util.ArrayList;

public class Equipe {


    private String nome = "";
    private ArrayList<Piloto> pilotos = new ArrayList<>();
    private ArrayList<Mecanico> mecanicos = new ArrayList<>();
    private ArrayList<Engenheiro> engenheiros = new ArrayList<>();
    private ArrayList<Carro> carros = new ArrayList<>();

    public void piloto(Piloto piloto){
        pilotos.add(piloto);
    }

    public void mecanico(Mecanico mecanico){
        mecanicos.add(mecanico);
    }

    public void engenheiro(Engenheiro engenheiro){
        engenheiros.add(engenheiro);
    }

    public void carro(Carro carro){
        carros.add(carro);
    }
    public Equipe(){

        String nome = "";
    }

    public Equipe(String nomeset){
        nome = nomeset;
    }

    public void setNome(String nomeset){nome = nomeset;}

    public String getNome(){return nome;}

    public String toString() {

        String texto = "\nNome da equipe: " + getNome();

        texto += "\nPiloto:\n";
        for (Piloto piloto : pilotos) {
            texto += piloto;
        }

        texto += "\nMecânico:\n";
        for (Mecanico mecanico : mecanicos) {
            texto += mecanico;
        }

        texto += "\nEngenheiro:\n";
        for (Engenheiro engenheiro : engenheiros) {
            texto += engenheiro;
        }
        
        texto += "\nCarro:\n";
        for (Carro carro : carros) {
            texto += carro;
        }

        return texto;
    }
    }

