import java.util.Stack;

public class pila_5 {
    public static boolean estaBalanceado(String expresion) {
        Stack<Character> pila = new Stack<>();

        for (char c : expresion.toCharArray()) {
            if (c == '(') {
                pila.push(c); // Si abre, guardamos
            } else if (c == ')') {
                if (pila.isEmpty()) return false; // Si cierra y no hay nada, está mal
                pila.pop(); // Si cierra y hay uno abierto, lo sacamos
            }
        }
        return pila.isEmpty(); // Si al final quedó vacía, todo cerró bien
    }

    public static void main(String[] args) {
        String prueba = "((1+2)*3)";
        System.out.println("¿La expresión " + prueba + " es correcta? " + estaBalanceado(prueba));

        String error = "((5+2)";
        System.out.println("¿La expresión " + error + " es correcta? " + estaBalanceado(error));
    }
}