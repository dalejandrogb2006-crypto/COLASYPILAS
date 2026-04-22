import java.util.Stack;

public class pila_2 {
    public static void main(String[] args) {
        Stack<String> historiNavegador = new Stack<>();

        historiNavegador.push("google.com");
        historiNavegador.push("youtube.com");
        historiNavegador.push("github.com");

        System.out.println("Historial actual: " + historiNavegador);


        String ultimaPagina = historiNavegador.pop();
        System.out.println("Regresando de: " + ultimaPagina);


        System.out.println("Ahora estás en: " + historiNavegador.peek());
    }
}
