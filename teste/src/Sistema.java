import java.util.ArrayList;
import java.util.Scanner;

public class Sistema {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Carro> carros = new ArrayList<>();
    static ArrayList<Piloto> pilotos = new ArrayList<>();
    static ArrayList<Mecanico> mecanicos = new ArrayList<>();
    static ArrayList<Engenheiro> engenheiros = new ArrayList<>();
    static ArrayList<Equipe> equipes = new ArrayList<>();
    static CalculoCorrida calculo = new CalculoCorrida();
    static Corrida corrida = new Corrida();

    public static void menu() { // Coletar todas as informações

        while(true) {
            System.out.println("TRABALHO DESENVOLVIDO POR GUSTAVO ELIAS LUIZ E GUSTAVO COSER DE SOUZA");
            System.out.println("----------------------------------------");
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar equipe");
            System.out.println("2 - Informar dados da corrida");
            System.out.println("3 - Listar pilotos");
            System.out.println("4 - Listar mecânicos");
            System.out.println("5 - Listar engenheiros");
            System.out.println("6 - Listar carros");
            System.out.println("7 - Listar equipes");
            System.out.println("8 - Mostrar classificação");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            int esc = sc.nextInt();

            switch (esc) {
                case 1:
                    System.out.println("----------------------------------------\nInforme os dados da equipe:\n----------------------------------------");

                    System.out.println("Nome da equipe:");
                    String nomeequipe = sc.next();
                    Equipe equipe = new Equipe(nomeequipe);

                    for (int c2 = 0; c2 <= 2; c2++) {
                        if (c2 == 0) {
                            System.out.println("--- Piloto ---");
                        }
                        if (c2 == 1) {
                            System.out.println("--- Mecânico ---");
                        }
                        if (c2 == 2) {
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
                            Piloto piloto = new Piloto(nome, idade, salario, numero, peso);
                            pilotos.add(piloto);
                            equipe.piloto(piloto);
                        }
                        //
                        if (c2 == 1) {
                            System.out.println("Especialidade: ");
                            String especialidade = sc.next();
                            Mecanico mecanico = new Mecanico(nome, idade, salario, especialidade);
                            mecanicos.add(mecanico);
                            equipe.mecanico(mecanico);
                        }
                        //
                        if (c2 == 2) {
                            System.out.println("Área: ");
                            String area = sc.next();
                            System.out.println("Experiência: ");
                            String experiencia = sc.next();
                            Engenheiro engenheiro = new Engenheiro(nome, idade, salario, area, experiencia);
                            engenheiros.add(engenheiro);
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

                    Carro carro = new Carro(modelo, numero, potencia, ano);
                    carros.add(carro);
                    equipe.carro(carro);
                    equipes.add(equipe);

                    break;
                case 2:
                    System.out.println("----------------------------------------\nInforme os dados da corrida:\n----------------------------------------");

                    System.out.println("Nome: ");
                    String nome = sc.next();
                    System.out.println("Local: ");
                    String local = sc.next();
                    System.out.println("Data: ");
                    String data = sc.next();
                    corrida = new Corrida(nome, local, data);
                    break;
                case 3:
                    mostrar(esc);
                    break;
                case 4:
                    mostrar(esc);
                    break;
                case 5:
                    mostrar(esc);
                    break;
                case 6:
                    mostrar(esc);
                    break;
                case 7:
                    mostrar(esc);
                    break;
                case 8:
                    calculo.calcularOrdem(carros);
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
            }
            if(esc == 0)
                break;
        }

    }

    public static void mostrar(int esc){ // Mostrar todas as informações

        switch(esc){

            case 3:
            for(int i = 0; i < pilotos.size(); i ++){
                System.out.println(pilotos.get(i).toString());
            }
                break;
            case 4:
                for(int i = 0; i < mecanicos.size(); i ++){
                    System.out.println(mecanicos.get(i).toString());
                }
                break;
            case 5:
                for(int i = 0; i < engenheiros.size(); i ++){
                    System.out.println(engenheiros.get(i).toString());
                }
                break;
            case 6:
                for(int i = 0; i < carros.size(); i ++){
                    System.out.println(carros.get(i).toString());
                }
                break;
            case 7:
                for(int i = 0; i < equipes.size(); i++){

                    System.out.println(equipes.get(i).toString());
                }
                break;
        }
}

    public static void main(String[]args){

        menu();
    }
}
