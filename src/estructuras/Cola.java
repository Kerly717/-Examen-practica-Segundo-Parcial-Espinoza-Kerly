package estructuras;

public class Cola<T> {
    private final Lista<T> datos = new Lista<>();

    public void add(T x) {
        datos.add(x);
    }

    public T poll() {
        return datos.pop();
    }

    public int size() {
        return datos.size();
    }
}
