import java.util.LinkedList;
import java.util.Queue;

public class cola_uno {
    public static void main(String[] args) {

        Queue<String> cola = new LinkedList<>();

        cola.add("Persona A");
        cola.add("Persona B");
        cola.add("Persona C");

        cola.poll();// "Persona A"


        System.out.println(cola);
        System.out.println("Tamaño: " + cola.size());
        System.out.println("¿Vacía?: " + cola.isEmpty());
    }
}






