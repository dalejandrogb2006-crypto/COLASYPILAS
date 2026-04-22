public class pila_3 {
    private static class Nodo {
        int valor;
        Nodo siguiente;
        Nodo(int valor) { this.valor = valor; }
    }

    private Nodo tope;

    public void push(int v) {
        Nodo nuevo = new Nodo(v);
        nuevo.siguiente = tope;
        tope = nuevo;
        System.out.println("Guardado: " + v);
    }

    public int pop() {
        if (tope == null) return -1;
        int v = tope.valor;
        tope = tope.siguiente;
        return v;
    }

    public static void main(String[] args) {
        pila_3 p = new pila_3();
        p.push(100);
        p.push(200);
        System.out.println("Salió: " + p.pop());
    }
}