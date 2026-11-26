package pruebas;

import servicios.Sistema;
import modelo.Estudiante;
import estructuras.*;

public class Pruebas {
    static int total;

    static void verificar(String nombre, Object esperado, Object real) {
        if (!esperado.equals(real))
            throw new AssertionError(nombre + ": esperado " + esperado + ", real " + real);
        System.out.println("OK | " + nombre + " | " + esperado + " | " + real);
        total++;
    }

    static void error(String nombre, Runnable r) {
        try {
            r.run();
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("OK | " + nombre + " | Excepcion controlada | " + e.getMessage());
            total++;
            return;
        }
        throw new AssertionError(nombre);
    }

    public static void main(String[] args) {
        total = 0;
        Sistema s = Sistema.ejemplo();
        verificar("Inorden", "[20, 30, 40, 50, 60, 70, 80]", s.recorrido("in"));
        verificar("Preorden", "[50, 30, 20, 40, 70, 60, 80]", s.recorrido("pre"));
        verificar("Posorden", "[20, 40, 30, 60, 80, 70, 50]", s.recorrido("pos"));
        s.eliminar(30);
        verificar("Eliminar dos hijos", "[20, 40, 50, 60, 70, 80]", s.recorrido("in"));
        verificar("Ausente", true, s.buscar(30) == null && s.buscarABB(30) == null);
        s.solicitar(50, "PC1");
        s.solicitar(70, "PC2");
        s.solicitar(20, "PC3");
        verificar("FIFO 1", "50 -> PC1", s.atender());
        verificar("FIFO 2", "70 -> PC2", s.atender());
        verificar("FIFO 3", "20 -> PC3", s.atender());
        error("Cola vacia", ()->s.atender());
        s.registrar(new Estudiante(90, "Temporal", "Software"));
        s.deshacer();
        verificar("LIFO 1", true, s.buscar(90) == null);
        s.deshacer();
        verificar("LIFO 2", true, s.buscar(30) != null && s.buscarABB(30) != null);
        verificar("BFS", "[PC1, SW1, PC3, SRV1, PC2]", s.red.bfs("PC1").toString());
        verificar("DFS", "[PC1, SW1, SRV1, PC2, PC3]", s.red.dfs("PC1").toString());
        verificar("Aislado", "[PC4]", s.red.noAlcanzables("PC1").toString());
        verificar("Recomendaciones", "[Diego (2 en común), Elena (1 en común)]", s.recomendar("Ana").toString());
        s.red.desconectar("SW1", "SRV1");
        verificar("Conectividad actualizada", "[SRV1, PC2, PC4]", s.red.noAlcanzables("PC1").toString());
        s.red.eliminar("SW1");
        verificar("Aristas entrantes eliminadas", "[PC3]", s.red.vecinos("PC1").toString());
        error("Duplicado", ()->s.registrar(new Estudiante(50, "X", "Software")));
        error("Nulo", ()->s.registrar(null));
        error("Matricula inexistente", ()->s.eliminar(999));
        error("Equipo inexistente", ()->s.red.bfs("X"));
        error("Solicitud invalida", ()->s.solicitar(999, "PC1"));
        error("Pila vacia", ()->new Sistema().deshacer());
        verificar("ABB vacio", "[]", new Sistema().recorrido("in"));
        s.modificar(new Estudiante(50, "Nuevo", "TI"));
        verificar("Modificar sincronizado", "Nuevo", s.buscarABB(50).nombre());
        verificar("Jerarquia sincronizada", true, s.jerarquia().contains("TI"));
        s.deshacer();
        verificar("Deshacer modificacion", "Estudiante 50", s.buscar(50).nombre());
        s.buscar(80);
        int sec = s.comparaciones;
        s.buscarABB(80);
        verificar("Comparacion ABB menor", true, s.comparacionesABB() < sec);
        ABB a = new ABB();
        for (int k : new int[]{50, 30, 70, 20}) {
            a.insertar(new Estudiante(k, "E" + k, "Software"));
        }
        a.eliminar(70);
        verificar("Eliminar hoja", "[20, 30, 50]", a.recorrido("in").toString());
        a.eliminar(30);
        verificar("Eliminar un hijo", "[20, 50]", a.recorrido("in").toString());
        a.eliminar(50);
        verificar("Eliminar raiz", "[20]", a.recorrido("in").toString());
        a.eliminar(20);
        verificar("Eliminar ultimo nodo", "[]", a.recorrido("in").toString());
        error("ABB inexistente", () -> a.eliminar(999));
        error("Recorrido invalido", () -> a.recorrido(null));
        error("Matricula negativa", () -> new Estudiante(-1, "X", "TI"));
        error("Nombre nulo", () -> new Estudiante(1, null, "TI"));
        Sistema t = Sistema.ejemplo();
        error("Equipo duplicado", () -> t.red.agregar("PC1"));
        error("Equipo nulo", () -> t.red.agregar(null));
        error("Peso invalido", () -> t.red.conectar("PC2", "PC1", 0));
        error("Arista duplicada", () -> t.red.conectar("PC1", "SW1", 1));
        error("Arista inexistente", () -> t.red.desconectar("PC4", "PC1"));
        t.red.conectar("PC2", "PC1", 1);
        verificar("BFS ciclo", "[PC1, SW1, PC3, SRV1, PC2]", t.red.bfs("PC1").toString());
        verificar("DFS ciclo", "[PC1, SW1, SRV1, PC2, PC3]", t.red.dfs("PC1").toString());
        t.social.agregar("Solo");
        verificar("Sin recomendaciones", "[]", t.recomendar("Solo").toString());
        t.social.conectar("Ana", "Diego", 1);
        verificar("Excluir amigo directo", "[Elena (1 en común)]", t.recomendar("Ana").toString());
        t.social.agregar("Fabio");
        t.social.conectar("Beto", "Fabio", 1);
        verificar("Empate alfabetico", "[Elena (1 en común), Fabio (1 en común)]", t.recomendar("Ana").toString());
        t.solicitar(50, "PC1");
        t.eliminar(50);
        verificar("Solicitud cancelada", "Solicitud cancelada por referencia eliminada: 50 -> PC1", t.atender());
        Vector<Integer> vector = new Vector<>();
        for (int i = 0; i < 100; i++) {
            vector.add(i);
        }
        verificar("Expansion vector", 99, vector.get(99));
        vector.remove(0);
        verificar("Desplazamiento vector", 1, vector.get(0));
        Lista<Integer> lista = new Lista<>();
        lista.add(1);
        lista.remove(1);
        lista.add(2);
        verificar("Lista reutilizada", 2, lista.pop());
        Sistema u = Sistema.ejemplo();
        error("Historial inicial limpio", () -> u.deshacer());
        String pre = u.recorrido("pre");
        String orden = u.listar();
        String ordenVector = u.listarVector();
        u.modificar(new Estudiante(50, "Editado", "Software"));
        verificar("Modificar conserva ABB", pre, u.recorrido("pre"));
        verificar("Modificar conserva lista", orden.replace("Estudiante 50", "Editado"), u.listar());
        verificar("Modificar conserva vector", ordenVector.replace("Estudiante 50", "Editado"), u.listarVector());
        u.deshacer();
        verificar("Deshacer conserva ABB", pre, u.recorrido("pre"));
        verificar("Deshacer conserva lista", orden, u.listar());
        u.eliminar(30);
        verificar("Sucesor preorden", "[50, 40, 20, 70, 60, 80]", u.recorrido("pre"));
        error("Modificar inexistente", () -> u.modificar(new Estudiante(999, "X", "TI")));
        error("Modificar nulo", () -> u.modificar(null));
        error("Recomendar inexistente", () -> u.recomendar("X"));
        error("Recomendar nulo", () -> u.recomendar(null));
        error("Auto conexión", () -> u.red.conectar("PC1", "PC1", 1));
        error("Conectar inexistente", () -> u.red.conectar("PC1", "X", 1));
        error("Amistad inexistente", () -> u.social.conectar("Ana", "X", 1));
        error("Solicitud equipo nulo", () -> u.solicitar(20, null));
        verificar("BFS aislado", "[PC4]", u.red.bfs("PC4").toString());
        verificar("BFS sumidero", "[PC2]", u.red.bfs("PC2").toString());
        error("Arista inversa", () -> u.red.desconectar("SW1", "PC1"));
        error("Buscar negativo", () -> u.buscar(-5));
        u.solicitar(20, "PC2");
        u.red.eliminar("PC2");
        u.red.agregar("PC2");
        verificar("Equipo recreado", "Solicitud cancelada por referencia eliminada: 20 -> PC2", u.atender());
        ABB grande = new ABB();
        for (int i = 1; i <= 20000; i++) grande.insertar(new Estudiante(i, "E", "TI"));
        verificar("ABB degenerado 20000", 20000, grande.recorrido("in").size());
        verificar("ABB posorden extremo", 20000, grande.recorrido("pos").get(0));
        grande.eliminar(20000);
        verificar("ABB eliminar extremo", 19999, grande.recorrido("pre").size());
        Grafo cadena = new Grafo(true);
        for (int i = 0; i < 20000; i++) cadena.agregar("V" + i);
        for (int i = 1; i < 20000; i++) cadena.conectar("V" + (i-1), "V" + i, 1);
        verificar("DFS cadena 20000", 20000, cadena.dfs("V0").size());
        System.out.println("TOTAL: " + total + " pruebas aprobadas");
    }
}
