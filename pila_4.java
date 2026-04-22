import java.util.Stack;

public class pila_4 {
    public static void main(String[] args) {
        Stack<String> editor = new Stack<>();

        System.out.println("--- Escribiendo el documento ---");
        editor.push("pantalla");
        editor.push("teclado");
        editor.push("mause");

        System.out.println("Texto actual: " + editor);

        // Simular Control + Z
        System.out.println("\nPresionando Ctrl+C...");
        editor.pop();

        System.out.println("Texto después de borrar: " + editor);

        // Agregar algo nuevo
        editor.push("esto esta ivertido");
        System.out.println("Texto final: " + editor);
    }
}