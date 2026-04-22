public class cola_dos { // Asegúrate que se llame igual que tu archivo
    private final int[] elementos;
    private int frente;
    private int fin;
    private int tamañoActual;
    private final int capacidad;

    // Constructor
    public cola_dos(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = new int[capacidad];
        this.frente = 0;
        this.tamañoActual = 0;
        this.fin = -1;
    }

    public void agregar(int valor) {
        if (tamañoActual == capacidad) {
            System.out.println("Error: La cola está llena");
            return;
        }
        fin = (fin + 1) % capacidad;
        elementos[fin] = valor;
        tamañoActual++;
    }

    public int eliminar() {
        if (tamañoActual == 0) {
            System.out.println("Error: La cola está vacía");
            return -1;
        }
        int valor = elementos[frente];
        frente = (frente + 1) % capacidad;
        tamañoActual--;
        return valor;
    }

    public static void main(String[] args) {
       
        cola_dos miCola = new cola_dos(3);

        miCola.agregar(10);
        miCola.agregar(20);
        miCola.agregar(30);

        System.out.println("Salio el: " + miCola.eliminar());

        miCola.agregar(40);
    }
}