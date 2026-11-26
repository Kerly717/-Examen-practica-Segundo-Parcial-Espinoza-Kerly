package estructuras;

public class Pila<T> {
    private final Lista<T> datos = new Lista<>();

    public void push(T x) {
        datos.push(x);
    }

    public T pop() {
        return datos.pop();
    }

    public int size() {
        return datos.size();
    }
}
