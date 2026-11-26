package estructuras;

public class Vector<T> {
    private Object[] datos = new Object[4];
    private int n;

    public int size() {
        return n;
    }

    public void add(T x) {
        if (x == null)
            throw new IllegalArgumentException("Dato nulo");
        if (n == datos.length) {
            Object[] a = new Object[n * 2];
            System.arraycopy(datos, 0, a, 0, n);
            datos = a;
        }
        datos[n++] = x;
    }

    @SuppressWarnings("unchecked")
    public T get(int i) {
        if (i < 0 || i >= n)
            throw new IndexOutOfBoundsException();
        return (T)datos[i];
    }

    public void set(int i, T dato) {
        get(i);
        if (dato == null) throw new IllegalArgumentException("Dato nulo");
        datos[i] = dato;
    }

    public void remove(int i) {
        get(i);
        for (int j = i; j < n - 1; j++)
            datos[j] = datos[j + 1];
        datos[--n] = null;
    }

    public boolean contains(T x) {
        for (int i = 0; i < n; i++)
            if (get(i).equals(x))
                return true;
        return false;
    }

    public String toString() {
        String s = "[";
        for (int i = 0; i < n; i++)
            s += (i == 0 ? "" : ", ") + get(i);
        return s + "]";
    }
}
