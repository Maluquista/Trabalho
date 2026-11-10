import java.util.ArrayList;

public class CalculoDespesas {

    public double calcularDespesas(
            ArrayList<Funcionario> funcionarios,
            ArrayList<Double> despesas) {

        double total = 0;

        //Soma salários funcionários
        for (int i = 0; i < funcionarios.size(); i++) {

            total += funcionarios.get(i).getSalario();

        }

        //Soma despesas corrida
        for (int i = 0; i < despesas.size(); i++) {

            total += despesas.get(i);

        }

        return total;//sakjdhsjkdsssssssssaaaadddddadddddddddaaaaaaddaaaaaaaaaaaaaaadaaaaaaaaaaaaaadddddddddddaaaaaaaaaaaaaaaaaaaasssssssssssssssssssssajhkjkasdjksadjkjksahdkjsajkdhjakdjsahdjklhahsjfkhasjdsajkdhjkashdkjsjdashdkasjhd
    }
}