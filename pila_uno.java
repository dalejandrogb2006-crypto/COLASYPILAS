public class pila_uno {
    private final int[] elementos;
    private int tope;
    private final int capacidad;

    // Constructor
    public pila_uno(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = new int[capacidad];
        this.tope = -1;
    }


    public void push(int valor) {
        if (tope == capacidad - 1) {
            System.out.println("Error: La pila llena (Stack Overflow)");
            return;
        }
        tope++;
        elementos[tope] = valor;
        System.out.println("Push: " + valor);
    }


    public int pop() {
        if (tope == -1) {
            System.out.println("Error: La pila vacía");
            return -1;
        }
        int valor = elementos[tope];
        tope--;
        return valor;
    }

    public int peek() {
        if (tope == -1) return -1;
        return elementos[tope];
    }

    public static void main(String[] args) {
        pila_uno miPila = new pila_uno(5);

        miPila.push(15);
        miPila.push(25);
        miPila.push(35);

        System.out.println("El de arriba es: " + miPila.peek()); // 30
        System.out.println("Sacando (pop): " + miPila.pop());   // Saca el 30
        System.out.println("Ahora el de arriba es: " + miPila.peek()); // 20
    }
}