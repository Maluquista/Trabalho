import java.util.ArrayList;
import java.util.Scanner;

public class Sistema {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Funcionario> funcionarios = new ArrayList<>();
    static ArrayList<Carro> carros = new ArrayList<>();
    static ArrayList<Piloto> pilotos = new ArrayList<>();
    static ArrayList<Mecanico> mecanicos = new ArrayList<>();
    static ArrayList<Engenheiro> engenheiros = new ArrayList<>();
    static ArrayList<Equipe> equipes = new ArrayList<>();
    static CalculoCorrida calculo = new CalculoCorrida();
    static Corrida corrida = new Corrida();

    public static void informar() { // Coletar todas as informações


        int c  = 0;
        while (true) {


            System.out.println("Deseja informar uma equipe de corrida? S/N");
            char r = sc.next().charAt(0);
            sc.nextLine();
            if(r == 'S' || r == 's') {


                System.out.println("----------------------------------------\nInforme os dados da equipe " + (c + 1) + " da corrida:\n----------------------------------------");

                System.out.println("Nome da equipe:");
                String nomeequipe = sc.nextLine();
                Equipe equipe = new Equipe(nomeequipe);

                System.out.println("Funcionários: \n");

                for(int c2 = 0; c2 <= 2; c2++) {
                    if (c2 == 0) {
                        System.out.println("--- Piloto ---");
                    }
                    if(c2 == 1){
                        System.out.println("--- Mecânico ---");
                    }
                    if(c2 == 2){
                        System.out.println("--- Engenheiro ---");
                    }

                    System.out.println("Nome: ");
                    String nome = sc.next();
                    System.out.println("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Salário: ");
                    double salario = sc.nextDouble();
                    sc.nextLine();

                    if (c2 == 0) {
                        System.out.println("Número: ");
                        int numero = sc.nextInt();
                        System.out.println("Peso: ");
                        String peso = sc.next();
                        System.out.println();
                        Piloto piloto = new Piloto(nome,idade,salario,numero,peso);
                        funcionarios.add(piloto);
                        equipe.piloto(piloto);
                    }
                    //
                    if (c2 == 1) {
                        System.out.println("Especialidade: ");
                        String especialidade = sc.next();
                        Mecanico mecanico = new Mecanico(nome,idade,salario,especialidade);
                        funcionarios.add(mecanico);
                        equipe.mecanico(mecanico);
                    }
                    //
                    if (c2 == 2) {
                        System.out.println("Área: ");
                        String area = sc.next();
                        System.out.println("Experiência: ");
                        String experiencia = sc.next();
                        Engenheiro engenheiro = new Engenheiro(nome,idade,salario,area,experiencia);
                        funcionarios.add(engenheiro);
                        equipe.engenheiro(engenheiro);
                    }
                }
                System.out.println("Carro: \n");
                System.out.println("Modelo: ");
                String modelo = sc.next();
                System.out.println("Número: ");
                int numero = sc.nextInt();
                System.out.println("Potência: ");
                int potencia = sc.nextInt();
                System.out.println("Ano: ");
                int ano = sc.nextInt();

                Carro carro = new Carro(modelo,numero,potencia,ano);
                carros.add(carro);
                equipe.carro(carro);
                equipes.add(equipe);
            }
            else{break;}
            c++;
        }

        System.out.println("----------------------------------------\nInforme os dados da corrida:\n----------------------------------------");

        System.out.println("Nome: ");
        String nome = sc.next();
        System.out.println("Local: ");
        String local = sc.next();
        System.out.println("Data: ");
        String data = sc.next();
        corrida = new Corrida(nome,local,data);
    }

    public static void mostrar(){ // Mostrar todas as informações

    for(int i = 0; i < equipes.size(); i++){

        System.out.println("\n===== EQUIPE " + (i + 1) + " =====");

        System.out.println(equipes.get(i).toString());
    }
        System.out.println("\n===== INFORMAÇÕES DA CORRIDA" + " =====");
        System.out.println(corrida.toString());
}

    public static void main(String[]args){

        System.out.println("TRABALHO DESENVOLVIDO POR GUSTAVO ELIAS LUIZ E GUSTAVO COSER DE SOUZA");
        System.out.println("----------------------------------------");
        informar();
        mostrar();
        calculo.calcularOrdem(carros);

    }
}
