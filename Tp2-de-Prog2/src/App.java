import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.HashSet;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Collections;
import java.util.Comparator;

public class App {
    public static void main(String[] args) throws Exception {
        int[] misnumeros = { 20, 10, 50, 5, 30 };
        misnumeros[2] = 40;
        System.out.println(misnumeros.length);

        for (int num : misnumeros) {
            System.out.println("Numero: " + num);
        }

        System.out.println("------------------------------");

        String[] nombres = { "Jose", "Carlos", "Ezequiel", "Pepe" };
        Arrays.sort(nombres);

        for (String lista : nombres) {
            System.out.println("Nombre: " + lista);
        }

        int nombrebuscado = Arrays.binarySearch(nombres, "Jose");
        System.out.println(nombrebuscado);

        System.out.println("-------------------------------");

        ArrayList<Integer> edades = new ArrayList<>();

        System.out.println("Metodo add");
        edades.add(20);
        edades.add(25);
        edades.add(30);

        System.out.println("Lista de edades: " + edades);

        System.out.println("--------------------------------");

        System.out.println("Metodo set");
        edades.set(2, 35);
        System.out.println("Lista de edades: " + edades);

        System.out.println("--------------------------------");
        System.out.println("Metodo get");

        int edad = edades.get(1);
        System.out.println("Edad de la posicion 1: "+ edad);

        System.out.println("--------------------------------");
        System.out.println("Metodo remove");

        edades.remove(2);
        System.out.println("Lista de edades: " + edades);
        
        System.out.println("--------------------------------");
        List<String> vocales = List.of("A","E","I","O","U");
        
        
        LinkedList<String> vocalesMutables = new LinkedList<>(vocales);
        vocalesMutables.add(2,"X"); 
        System.out.println("La Vocal: "+vocalesMutables);

        System.out.println("---------------------------------");
        
        HashSet<Integer> numerosUnicos =new HashSet <>();
        numerosUnicos.add(1);
        numerosUnicos.add(1);
        numerosUnicos.add(1);
        numerosUnicos.add(2);
        numerosUnicos.add(3);
        
        System.out.println("Numeros Unicos: " + numerosUnicos.size());

        System.out.println("Contiene 1: " + numerosUnicos.contains(1));

        numerosUnicos.remove(1);

        System.out.println("Numeros: " + numerosUnicos);
        
        System.out.println("---------------------------------");
        
        ArrayDeque<Integer> numeros = new ArrayDeque<>();
        numeros.addFirst(10);
        numeros.addFirst(5);
        numeros.addLast(20);
        numeros.addLast(25);

        numeros.removeFirst();
        numeros.removeLast();

        System.out.println("Numeros: " + numeros);

        System.out.println("---------------------------------");
        
        HashMap<Integer, String> nombres_personas = new HashMap<>();
        nombres_personas.put(1, "Jose");
        nombres_personas.put(2, "Carlos");
        nombres_personas.put(3, "Ezequiel");

        System.out.println("Nombre de la persona con la clave 1: " + nombres_personas.get(1));

        nombres_personas.replace(1, "Juan");
        System.out.println("Nombre de la persona con la clave 1: " + nombres_personas.get(1));

        nombres_personas.remove(2);
        System.out.println("Nombres de personas: " + nombres_personas);

        System.out.println("---------------------------------");
        TreeMap<Integer, String> nombres_ordenados = new TreeMap<>();
        nombres_ordenados.put(1, "Ezequiel");
        nombres_ordenados.put(2, "Carlos");
        nombres_ordenados.put(3, "Jose");

        for (Integer clave : nombres_ordenados.keySet()) {
            System.out.println("Clave: " + clave + ", Valor: " + nombres_ordenados.get(clave));
        }
        
        System.out.println("---------------------------------");

        ArrayList<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado(30, "Jose"));
        empleados.add(new Empleado(25, "Carlos"));

        Collections.sort(empleados);
        System.out.println("Empleados ordenados por edad:"+empleados);
        
        Collections.sort(empleados, new ComparaNombres());
        System.out.println("Empleados ordenados por nombre:"+empleados);
        
        System.out.println("---------------------------------");

    }
}
