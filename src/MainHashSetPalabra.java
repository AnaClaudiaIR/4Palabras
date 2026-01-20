import java.util.HashSet;

public class MainHashSetPalabra {
    public static void main(String[] args) {
        HashSet<String> palabras = new HashSet<String>();

        //Agregar las palabras al HashSet
        palabras.add("Hola");
        palabras.add("Hola");
        palabras.add("Hola");
        palabras.add("Gato");
        palabras.add("Gato");
        palabras.add("Tortuga");
        palabras.add("Pez");
        palabras.add("Avestruz");

        //Imprimir las palabras
        System.out.println("---Lista de palabras---");
        for (String palabra : palabras) {
            System.out.println(palabra);
        }
    }
}