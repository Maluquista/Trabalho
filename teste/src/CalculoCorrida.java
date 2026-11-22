import java.util.ArrayList;

public class CalculoCorrida {

    public void calcularOrdem(ArrayList<Carro> carros) {

        //cópia da lista original
        ArrayList<Carro> ordem = new ArrayList<Carro>(carros);

        Carro aux;

        //Ordena pela potencia
        for (int i = 0; i < ordem.size() - 1; i++) {

            for (int j = i + 1; j < ordem.size(); j++) {

                if (ordem.get(i).getPotencia() <
                        ordem.get(j).getPotencia()) {

                    aux = ordem.get(i);

                    ordem.set(i, ordem.get(j));

                    ordem.set(j, aux);
                }
            }
        }

        // Exibe a ordem da corrida
        System.out.println("\n===== ORDEM DA CORRIDA =====");

        for (int i = 0; i < ordem.size(); i++) {

            System.out.println("\n" + (i + 1) + "º Lugar");

            System.out.println("Carro: " +
                    ordem.get(i).getModelo());

            System.out.println("Potência: " +
                    ordem.get(i).getPotencia() + " CV");
        }
    }

}