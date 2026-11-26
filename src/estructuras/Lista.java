package estructuras;

public class Lista<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> sig;

        Nodo(T d) {
            dato = d;
        }
    }
    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int n;

    public int size() {
        return n;
    }

    public void add(T d) {
        if (d == null)
            throw new IllegalArgumentException("Dato nulo");
        Nodo<T> a = new Nodo<>(d);
        if (ultimo == null) {
            primero = a;
        } else {
            ultimo.sig = a;
        }
        ultimo = a;
        n++;
    }

    public void push(T d) {
        if (d == null)
            throw new IllegalArgumentException("Dato nulo");
        Nodo<T> a = new Nodo<>(d);
        a.sig = primero;
        primero = a;
        if (ultimo == null)
            ultimo = a;
        n++;
    }

    public T pop() {
        if (primero == null)
            throw new IllegalStateException("Estructura vacia");
        T d = primero.dato;
        primero = primero.sig;
        if (primero == null)
            ultimo = null;
        n--;
        return d;
    }

    public T get(int i) {
        if (i < 0 || i >= n)
            throw new IndexOutOfBoundsException();
        Nodo<T> a = primero;
        while (i-- > 0)
            a = a.sig;
        return a.dato;
    }

    public void reemplazar(T anterior, T nuevo) {
        if (nuevo == null) throw new IllegalArgumentException("Dato nulo");
        for (Nodo<T> a = primero; a != null; a = a.sig) {
            if (a.dato.equals(anterior)) {
                a.dato = nuevo;
                return;
            }
        }
        throw new IllegalArgumentException("Dato inexistente");
    }

    public void remove(T d) {
        Nodo<T> p = null;
        Nodo<T> a = primero;
        while (a != null && !a.dato.equals(d)) {
            p = a;
            a = a.sig;
        }
        if (a == null)
            return;
        if (p == null) {
            primero = a.sig;
        } else {
            p.sig = a.sig;
        }
        if (a == ultimo)
            ultimo = p;
        n--;
    }

    public String toString() {
        String s = "[";
        for (Nodo<T> a = primero; a != null; a = a.sig)
            s += (a == primero ? "" : ", ") + a.dato;
        return s + "]";
    }
}
