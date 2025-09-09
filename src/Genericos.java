import java.util.List;
import java.util.ArrayList;

public class Genericos {

    public static <T> void imprimirLista(List<T> lista) {
        for (T elemento : lista) {
            System.out.println(elemento);
        }
    }

    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(20);
        numeros.add(30);
        numeros.add(40);

        System.out.println("Lista de enteros:");
        imprimirLista(numeros);

        List<String> nombres = new ArrayList<>();
        nombres.add("Ignacio");
        nombres.add("Emilia");
        nombres.add("Luciano");

        System.out.println("\nLista de cadenas:");
        imprimirLista(nombres);
    }
}
