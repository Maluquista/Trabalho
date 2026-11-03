import java.util.ArrayList;
import java.util.Scanner;

public class Sistema {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Funcionario> funcionarios = new ArrayList<>();
    static ArrayList<Carro> carros = new ArrayList<>();
    static ArrayList<Piloto> pilotos = new ArrayList<>();
    static ArrayList<Mecanico> mecanicos = new ArrayList<>();
    static ArrayList<Engenheiro> engenheiros = new ArrayList<>();

    public void informar() {

        while (true) {
            int c  = 0;
            System.out.println("----------------------------------------\nInforme os dados da equipe" + (c + 1) + " da corrida:\n----------------------------------------");

            System.out.println("Funcionários = \n");
            System.out.println("Piloto: ");
            String piloto = sc.next();
            System.out.println();
            System.out.println("Mecânico: ");
            String mecanico = sc.next();
            System.out.println("Engenheiro: ");

            System.out.println("Carro = \n");
            System.out.println("Modelo: ");
            String modelo = sc.next();
            System.out.println("Número: ");
            int numero = sc.nextInt();
            System.out.println("Potência: ");
            int potencia = sc.nextInt();
            System.out.println("Ano: ");
            int ano = sc.nextInt();
            
        }

    }
    public static void main(String[]args){




    }
}
