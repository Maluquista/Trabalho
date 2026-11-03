import java.util.ArrayList;

public class CalculoCorrida {

    public String calcularOrdem(ArrayList<Carro> carros) {

        Carro aux;

        // Ordenar pela potência
        for (int i = 0; i < carros.size() - 1; i++) {

            for (int j = i + 1; j < carros.size(); j++) {

                if (carros.get(i).getPotencia() <
                    carros.get(j).getPotencia()) {

                    aux = carros.get(i);

                    carros.set(i, carros.get(j));

                    carros.set(j, aux);
                }
            }
        }

        // Mostrar resultado
        String resultado = "ORDEM DE CHEGADA\n";

        for (int i = 0; i < carros.size(); i++) {

            resultado += "\n" + (i + 1) + "º Lugar";
            resultado += "\nModelo: " +
                         carros.get(i).getModelo();

            resultado += "\nPotência: " +
                         carros.get(i).getPotencia() + " CV\n";
        }

        return resultado;
    }

}