package estructuras;

import modelo.Estudiante;

public class ABB {

    private static class Nodo {
        Estudiante e;
        Nodo iz;
        Nodo de;

        Nodo(Estudiante e) {
            this.e = e;
        }
    }
    private Nodo raiz;
    public int comparaciones;

    public Estudiante buscar(int k) {
        if (k <= 0) throw new IllegalArgumentException("Matrícula inválida");
        comparaciones = 0;
        Nodo a = raiz;
        while (a != null) {
            comparaciones++;
            if (k == a.e.matricula())
                return a.e;
            a = k < a.e.matricula() ? a.iz : a.de;
        }
        return null;
    }

    public void insertar(Estudiante e) {
        if (e == null) throw new IllegalArgumentException("Dato nulo");
        if (raiz == null) {
            raiz = new Nodo(e);
            return;
        }
        Nodo actual = raiz;
        while (true) {
            int k = e.matricula();
            if (k == actual.e.matricula()) throw new IllegalArgumentException("Duplicado");
            if (k < actual.e.matricula()) {
                if (actual.iz == null) { actual.iz = new Nodo(e); return; }
                actual = actual.iz;
            } else {
                if (actual.de == null) { actual.de = new Nodo(e); return; }
                actual = actual.de;
            }
        }
    }

    public void actualizar(Estudiante e) {
        if (e == null) throw new IllegalArgumentException("Dato nulo");
        Nodo a = raiz;
        while (a != null) {
            if (a.e.matricula() == e.matricula()) {
                a.e = e;
                return;
            }
            a = e.matricula() < a.e.matricula() ? a.iz : a.de;
        }
        throw new IllegalArgumentException("Matrícula inexistente");
    }

    public void eliminar(int k) {
        Nodo padre = null;
        Nodo a = raiz;
        while (a != null && a.e.matricula() != k) {
            padre = a;
            a = k < a.e.matricula() ? a.iz : a.de;
        }
        if (a == null) throw new IllegalArgumentException("Matrícula inexistente");
        // Sustituir por el sucesor y eliminar físicamente ese nodo.
        if (a.iz != null && a.de != null) {
            Nodo sucesor = a.de;
            padre = a;
            while (sucesor.iz != null) {
                padre = sucesor;
                sucesor = sucesor.iz;
            }
            a.e = sucesor.e;
            a = sucesor;
        }
        Nodo hijo = a.iz != null ? a.iz : a.de;
        if (padre == null) raiz = hijo;
        else if (padre.iz == a) padre.iz = hijo;
        else padre.de = hijo;
    }

    private record Paso(Nodo nodo, boolean emitir) {}

    public Vector<Integer> recorrido(String orden) {
        if (!"pre".equals(orden) && !"in".equals(orden) && !"pos".equals(orden)) {
            throw new IllegalArgumentException("Recorrido inválido");
        }
        Vector<Integer> resultado = new Vector<>();
        Pila<Paso> pila = new Pila<>();
        if (raiz != null) pila.push(new Paso(raiz, false));
        while (pila.size() > 0) {
            Paso paso = pila.pop();
            Nodo a = paso.nodo();
            if (paso.emitir()) {
                resultado.add(a.e.matricula());
                continue;
            }
            // Apilar en orden inverso al orden de visita.
            if (orden.equals("pos")) pila.push(new Paso(a, true));
            if (a.de != null) pila.push(new Paso(a.de, false));
            if (orden.equals("in")) pila.push(new Paso(a, true));
            if (a.iz != null) pila.push(new Paso(a.iz, false));
            if (orden.equals("pre")) pila.push(new Paso(a, true));
        }
        return resultado;
    }
}
