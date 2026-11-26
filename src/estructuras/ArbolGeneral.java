package estructuras;

import modelo.Estudiante;

public class ArbolGeneral {

    private static class Nodo {
        String nombre;
        Vector<Nodo> hijos = new Vector<>();

        Nodo(String n) {
            nombre = n;
        }

        Nodo hijo(String n) {
            for (int i = 0; i < hijos.size(); i++)
                if (hijos.get(i).nombre.equals(n))
                    return hijos.get(i);
            Nodo a = new Nodo(n);
            hijos.add(a);
            return a;
        }
    }
    private Nodo raiz = new Nodo("Universidad Tecnica de Ambato");

    public void reconstruir(Vector<Estudiante> estudiantes) {
        raiz = new Nodo("Universidad Tecnica de Ambato");
        Nodo f = raiz.hijo("FISEI");
        for (int i = 0; i < estudiantes.size(); i++) {
            Estudiante e = estudiantes.get(i);
            f.hijo(e.carrera()).hijo(e.toString());
        }
    }

    public String mostrar() {
        return mostrar(raiz, "");
    }

    private String mostrar(Nodo a, String sangria) {
        String s = sangria + a.nombre + "\n";
        for (int i = 0; i < a.hijos.size(); i++)
            s += mostrar(a.hijos.get(i), sangria + "  ");
        return s;
    }
}
