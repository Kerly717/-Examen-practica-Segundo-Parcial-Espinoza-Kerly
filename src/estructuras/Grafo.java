package estructuras;

public class Grafo {

    private record Arista(String destino, int peso) {
        public String toString() { return destino + " (peso " + peso + ")"; }
    }

    private static class Vertice {
        String id;
        final long version;
        Vector<Arista> aristas = new Vector<>();

        Vertice(String id, long version) {
            this.version = version;
            this.id = id;
        }
    }
    private final Vector<Vertice> vertices = new Vector<>();
    private final boolean dirigido;
    private long secuencia;

    public long version(String id) { return exigir(id).version; }

    public Grafo(boolean dirigido) {
        this.dirigido = dirigido;
    }

    private Vertice buscar(String id) {
        for (int i = 0; i < vertices.size(); i++)
            if (vertices.get(i).id.equals(id))
                return vertices.get(i);
        return null;
    }

    private Vertice exigir(String id) {
        Vertice v = buscar(id);
        if (v == null)
            throw new IllegalArgumentException("Vertice inexistente: " + id);
        return v;
    }

    public void agregar(String id) {
        if (id == null || id.isBlank() || buscar(id) != null)
            throw new IllegalArgumentException("ID invalido o duplicado");
        vertices.add(new Vertice(id, ++secuencia));
    }

    public boolean existe(String id) {
        return buscar(id) != null;
    }

    public Vector<String> vecinos(String id) {
        Vector<String> v = new Vector<>();
        Vertice a = exigir(id);
        for (int i = 0; i < a.aristas.size(); i++)
            v.add(a.aristas.get(i).destino());
        return v;
    }

    public void conectar(String a, String b, int peso) {
        Vertice x = exigir(a);
        Vertice y = exigir(b);
        if (a.equals(b) || peso <= 0 || vecinos(a).contains(b))
            throw new IllegalArgumentException("Conexion invalida o duplicada");
        x.aristas.add(new Arista(b, peso));
        if (!dirigido)
            y.aristas.add(new Arista(a, peso));
    }

    private void quitar(Vertice a, String b) {
        for (int i = 0; i < a.aristas.size(); i++) if (a.aristas.get(i).destino().equals(b)) {
            a.aristas.remove(i);
            return;
        }
    }

    public void desconectar(String a, String b) {
        Vertice x = exigir(a);
        Vertice y = exigir(b);
        if (!vecinos(a).contains(b))
            throw new IllegalArgumentException("Conexion inexistente");
        quitar(x, b);
        if (!dirigido)
            quitar(y, a);
    }

    public void eliminar(String id) {
        Vertice a = exigir(id);
        for (int i = 0; i < vertices.size(); i++) {
            Vertice v = vertices.get(i);
            quitar(v, id);
        }
        for (int i = 0; i < vertices.size(); i++) if (vertices.get(i) == a) {
            vertices.remove(i);
            break;
        }
    }

    public Vector<String> bfs(String inicio) {
        exigir(inicio);
        Vector<String> vistos = new Vector<>();
        // Marcar al encolar evita repetir vertices incluso con ciclos.
        Cola<String> q = new Cola<>();
        q.add(inicio);
        vistos.add(inicio);
        while (q.size() > 0) {
            Vector<String> v = vecinos(q.poll());
            for (int i = 0; i < v.size(); i++) if (!vistos.contains(v.get(i))) {
                vistos.add(v.get(i));
                q.add(v.get(i));
            }
        }
        return vistos;
    }

    public Vector<String> dfs(String inicio) {
        exigir(inicio);
        Vector<String> vistos = new Vector<>();
        Pila<String> pila = new Pila<>();
        pila.push(inicio);
        while (pila.size() > 0) {
            String actual = pila.pop();
            if (vistos.contains(actual)) continue;
            vistos.add(actual);
            Vector<String> ns = vecinos(actual);
            // Orden inverso para visitar primero al primer vecino insertado.
            for (int i = ns.size() - 1; i >= 0; i--) {
                if (!vistos.contains(ns.get(i))) pila.push(ns.get(i));
            }
        }
        return vistos;
    }

    public Vector<String> noAlcanzables(String inicio) {
        Vector<String> v = bfs(inicio);
        Vector<String> r = new Vector<>();
        for (int i = 0; i < vertices.size(); i++)
            if (!v.contains(vertices.get(i).id))
                r.add(vertices.get(i).id);
        return r;
    }

    public String mostrar() {
        String s = "";
        for (int i = 0; i < vertices.size(); i++) {
            Vertice v = vertices.get(i);
            s += v.id + ": " + v.aristas + "\n";
        }
        return s;
    }
}
