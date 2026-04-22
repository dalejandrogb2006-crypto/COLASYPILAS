import java.util.LinkedList;
import java.util.Queue;

public class cola_5 {
    public static void main(String[] args) {
        Queue<Integer> ticketsTurno = new LinkedList<>();

        // Agregamos turnos del 101 al 105
        for (int i = 101; i <= 105; i++) {
            ticketsTurno.add(i);
        }

        System.out.println("Cola de turnos generada: " + ticketsTurno);

        // Buscar un turno específico (Algo un poco más avanzado pero básico)
        int buscar = 103;
        if (ticketsTurno.contains(buscar)) {
            System.out.println("El turno " + buscar + " sí está en la fila.");
        }

        // Vaciar la cola completamente
        System.out.println("Vaciando todos los turnos...");
        ticketsTurno.clear();

        System.out.println("La cola ahora tiene: " + 0 + " elementos.");
    }
}