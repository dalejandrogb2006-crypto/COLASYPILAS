import java.util.ArrayDeque;
import java.util.Queue;

public class cola_4 {
    public static void main(String[] args) {
        Queue<String> documentos = new ArrayDeque<>();

        // Llenando la cola de impresión
        documentos.add("Examen_Final.pdf");
        documentos.add("Receta_Cocina.docx");
        documentos.add("Foto_Familia.jpg");
        documentos.add("Contrato_Trabajo.pdf");

        System.out.println("=== IMPRESORA OFFICE-JET 500 ===");

        // Procesar hasta que no quede nada
        while (!documentos.isEmpty()) {
            String actual = documentos.poll();
            System.out.println("[IMPRIMIENDO]: " + actual + " ... LISTO");

            // Simulación de espera
            System.out.println("Quedan " + documentos.size() + " archivos en espera.");
        }

        System.out.println("=== TRABAJO TERMINADO ===");
    }
}