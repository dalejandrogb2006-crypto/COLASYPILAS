import java.util.LinkedList;

public class cola_3 {
    public static void main(String[] args) {
        // Usamos LinkedList porque es muy fácil de entender
        LinkedList<String> filaTienda = new LinkedList<>();

        System.out.println("--- INICIO DE LA JORNADA ---");

        // Agregar elementos
        filaTienda.add("Cliente Juan");
        filaTienda.add("Cliente Maria");
        filaTienda.add("Cliente Pedro");
        filaTienda.add("Cliente Ana");

        // Mostrar estado actual
        System.out.println("Personas en fila: " + filaTienda.size());
        System.out.println("Fila completa: " + filaTienda);

        // Atender a un par de personas
        System.out.println("\nAtendiendo a: " + filaTienda.poll()); // Saca al primero
        System.out.println("Atendiendo a: " + filaTienda.poll()); // Saca al segundo

        // Ver quién sigue sin sacarlo
        if (!filaTienda.isEmpty()) {
            System.out.println("El siguiente en el mostrador es: " + filaTienda.peek());
        }

        System.out.println("Fila final: " + filaTienda);
    }
}