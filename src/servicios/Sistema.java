package servicios;

import estructuras.*;
import modelo.Estudiante;

public class Sistema {
    private final Vector<Estudiante> vector = new Vector<>();
    private final Lista<Estudiante> lista = new Lista<>();
    private final ABB abb = new ABB();
    private final ArbolGeneral arbol = new ArbolGeneral();
    private final Pila<Operacion> historial = new Pila<>();
    private final Cola<Solicitud> solicitudes = new Cola<>();
    public final Grafo red = new Grafo(true);
    public final Grafo social = new Grafo(false);
    public int comparaciones;

    private record Operacion(String descripcion, Runnable accion) {}

    private record Solicitud(int matricula, String equipo, long version) {
        public String toString() {
            return matricula + " -> " + equipo;
        }
    }

    public Estudiante buscar(int k) {
        if (k <= 0) throw new IllegalArgumentException("Matrícula inválida");
        comparaciones = 0;
        for (int i = 0; i < vector.size(); i++) {
            comparaciones++;
            if (vector.get(i).matricula() == k)
                return vector.get(i);
        }
        return null;
    }

    public Estudiante buscarABB(int k) {
        return abb.buscar(k);
    }

    public int comparacionesABB() {
        return abb.comparaciones;
    }

    private void agregar(Estudiante e) {
        if (e == null || buscar(e.matricula()) != null)
            throw new IllegalArgumentException("Nulo o matricula duplicada");
        vector.add(e);
        lista.add(e);
        abb.insertar(e);
        arbol.reconstruir(vector);
    }

    private Estudiante quitar(int k) {
        Estudiante e = buscar(k);
        if (e == null)
            throw new IllegalArgumentException("Matricula inexistente");
        for (int i = 0; i < vector.size(); i++) if (vector.get(i).matricula() == k) {
            vector.remove(i);
            break;
        }
        lista.remove(e);
        abb.eliminar(k);
        arbol.reconstruir(vector);
        return e;
    }

    public void registrar(Estudiante e) {
        agregar(e);
        historial.push(new Operacion("Registro de " + e.matricula(), () -> quitar(e.matricula())));
    }

    public void eliminar(int k) {
        Estudiante e = quitar(k);
        historial.push(new Operacion("Eliminación de " + k, () -> agregar(e)));
    }

    private Estudiante actualizar(Estudiante e) {
        if (e == null) throw new IllegalArgumentException("Dato nulo");
        Estudiante anterior = buscar(e.matricula());
        if (anterior == null) throw new IllegalArgumentException("Matrícula inexistente");
        for (int i = 0; i < vector.size(); i++) {
            if (vector.get(i).matricula() == e.matricula()) {
                vector.set(i, e);
                break;
            }
        }
        lista.reemplazar(anterior, e);
        abb.actualizar(e);
        arbol.reconstruir(vector);
        return anterior;
    }

    public void modificar(Estudiante e) {
        Estudiante anterior = actualizar(e);
        historial.push(new Operacion("Modificación de " + e.matricula(), () -> actualizar(anterior)));
    }

    public String deshacer() {
        if (historial.size() == 0) throw new IllegalStateException("No hay operaciones para deshacer");
        Operacion operacion = historial.pop();
        operacion.accion().run();
        return "Operación deshecha: " + operacion.descripcion();
    }

    public String listarVector() { return vector.toString(); }

    public String listar() {
        return lista.toString();
    }

    public String jerarquia() {
        return arbol.mostrar();
    }

    public String recorrido(String o) {
        return abb.recorrido(o).toString();
    }

    public void solicitar(int k, String equipo) {
        if (buscar(k) == null || !red.existe(equipo))
            throw new IllegalArgumentException("Estudiante o equipo inexistente");
        solicitudes.add(new Solicitud(k, equipo, red.version(equipo)));
    }

    public String atender() {
        if (solicitudes.size() == 0) throw new IllegalStateException("No hay solicitudes pendientes");
        Solicitud solicitud = solicitudes.poll();
        if (buscar(solicitud.matricula()) == null || !red.existe(solicitud.equipo()) || red.version(solicitud.equipo()) != solicitud.version())
            return "Solicitud cancelada por referencia eliminada: " + solicitud;
        return solicitud.toString();
    }

    public record Recomendacion(String nombre, int comunes) {
        public String toString() { return nombre + " (" + comunes + " en común)"; }
    }

    public Vector<Recomendacion> recomendar(String usuario) {
        Vector<String> amigos = social.vecinos(usuario);
        // Explorar amigos de amigos, excluyendo al usuario y contactos directos.
        Vector<String> candidatos = new Vector<>();
        for (int i = 0; i < amigos.size(); i++) {
            Vector<String> ns = social.vecinos(amigos.get(i));
            for (int j = 0; j < ns.size(); j++) {
                String n = ns.get(j);
                if (!n.equals(usuario) && !amigos.contains(n) && !candidatos.contains(n))
                    candidatos.add(n);
            }
        }
        Vector<Recomendacion> r = new Vector<>();
        while (candidatos.size() > 0) {
            int mejor = -1;
            int max = -1;
            for (int i = 0; i < candidatos.size(); i++) {
                int c = 0;
                Vector<String> ns = social.vecinos(candidatos.get(i));
                for (int j = 0; j < amigos.size(); j++)
                    if (ns.contains(amigos.get(j)))
                        c++;
                if (c > max || (c == max && candidatos.get(i).compareTo(candidatos.get(mejor)) < 0)) {
                    max = c;
                    mejor = i;
                }
            }
            r.add(new Recomendacion(candidatos.get(mejor), max));
            candidatos.remove(mejor);
        }
        return r;
    }

    public static Sistema ejemplo() {
        Sistema s = new Sistema();
        for (int k : new int[]{50, 30, 70, 20, 40, 60, 80})
            s.agregar(new Estudiante(k, "Estudiante " + k, k >= 60 ? "Telecomunicaciones" : "Software"));
        for (String id : new String[]{"PC1", "SW1", "SRV1", "PC2", "PC3", "PC4"})
            s.red.agregar(id);
        s.red.conectar("PC1", "SW1", 1);
        s.red.conectar("SW1", "SRV1", 2);
        s.red.conectar("SRV1", "PC2", 1);
        s.red.conectar("PC1", "PC3", 3);
        for (String n : new String[]{"Ana", "Beto", "Carla", "Diego", "Elena"})
            s.social.agregar(n);
        s.social.conectar("Ana", "Beto", 1);
        s.social.conectar("Ana", "Carla", 1);
        s.social.conectar("Beto", "Diego", 1);
        s.social.conectar("Carla", "Diego", 1);
        s.social.conectar("Carla", "Elena", 1);
        return s;
    }
}
