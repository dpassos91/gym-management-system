
package Os.Maiores;

import java.sql.Array;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        String[] amigos = {"Celso", "Filipe", "Carla", "Ana"};
        ArrayList<String> amigoslista = new ArrayList<>(Arrays.asList("Felismina", "Andrioleta", "Margarida", "Gilberto", "silva"));

        System.out.println("ARRAY");
        System.out.println("tamanho do array: " + amigos.length);
        System.out.println(amigos[2]);

        System.out.println("\nArrayList");
        System.out.println(amigoslista.get(2));
        System.out.println("tamanho da lista: " + amigoslista.size());
        amigoslista.add("nova Adição");
        System.out.println(amigoslista.getLast());
        amigoslista.remove(4);
        System.out.println(amigoslista);
        amigoslista.set(0, "amigo0");
        System.out.println(amigoslista);

        ArrayList<String> amigosnova = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            amigosnova.add(i, ("Amigo" + i));
        }

        System.out.println(amigosnova);
        amigosnova.add("Comprar ovos");
        System.out.println(amigosnova);
        ArrayList<Integer> notas = new ArrayList<>(Arrays.asList(18, 19, 9, 14));
        System.out.println("ArrayList de notas: " + notas);
        notas.set(2, 15);
        System.out.println("ArrayList com nota 9 mudada para 15: " + notas);
        System.out.println("Primeira nota: " + notas.getFirst());
        System.out.println("Última nota: " + notas.getLast());
        System.out.println("Array antes de sort: " + notas);
        Collections.sort(notas);
        System.out.println("Array depois de sort: " + notas);
        Collections.replaceAll(notas, 18, 25);
        System.out.println(notas);
        notas.add(18);
        notas.add(18);
        System.out.println("Array depois de add 2x 18:" + notas);
        Collections.replaceAll(notas, 18, 25);
        System.out.println(notas);
        notas.set(2,null);
        System.out.println(notas);
    }


}