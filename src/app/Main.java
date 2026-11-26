package app;

import java.util.Scanner;
import servicios.Sistema;
import modelo.Estudiante;
import pruebas.Pruebas;

public class Main {
    private static final boolean COLOR = System.getenv("NO_COLOR") == null;
    private static final String CYAN = "\u001B[36m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RESET = "\u001B[0m";
    private static final String LINEA = "============================================================";

    private static String color(String texto, String tono) {
        return COLOR ? tono + texto + RESET : texto;
    }

    private static void modulo(String titulo, String... opciones) {
        System.out.println(color("\n" + titulo, CYAN));
        for (String opcion : opciones) {
            System.out.println("  " + opcion);
        }
    }

    private static void menu() {
        System.out.println(color("\n" + LINEA, CYAN));
        System.out.println("            UNIVERSIDAD TÉCNICA DE AMBATO");
        System.out.println("                       SIGAC-UTA");
        System.out.println("     Sistema de Gestión Académica y Conectividad");
        System.out.println("               Responsable: Kerly Espinoza");
        System.out.println(color(LINEA, CYAN));
        modulo("M01 | GESTIÓN DE ESTUDIANTES",
                "[01] Registrar estudiante", "[02] Buscar y comparar",
                "[03] Modificar estudiante", "[04] Eliminar estudiante",
                "[05] Listar estudiantes");
        modulo("M02 | ATENCIÓN E HISTORIAL",
                "[06] Solicitar laboratorio", "[07] Atender solicitud FIFO",
                "[08] Deshacer operación LIFO");
        modulo("M03 | ORGANIZACIÓN ACADÉMICA",
                "[09] Mostrar jerarquía", "[10] Recorridos del ABB");
        modulo("M04 | RED DE LABORATORIOS",
                "[11] Registrar equipo", "[12] Conectar equipos",
                "[13] Desconectar equipos", "[14] Eliminar equipo",
                "[15] BFS, DFS y conectividad", "[16] Mostrar red");
        modulo("M05 | RED SOCIAL ACADÉMICA",
                "[17] Registrar usuario", "[18] Agregar amistad",
                "[19] Recomendar contactos", "[21] Eliminar amistad");
        modulo("M06 | VERIFICACIÓN DEL SISTEMA", "[20] Ejecutar pruebas integradoras");
        System.out.println(color("\n  [00] Salir del sistema", YELLOW));
        System.out.println(color(LINEA, CYAN));
    }

    static final Scanner sc = new Scanner(System.in);

    static String leer(String p) {
        System.out.print(color(p + ": ", CYAN));
        return sc.nextLine().trim();
    }

    static int numero(String p) {
        return Integer.parseInt(leer(p));
    }

    static Estudiante estudiante() {
        return new Estudiante(numero("Matricula"), leer("Nombre"), leer("Carrera"));
    }

    public static void main(String[] args) {
        Sistema s = Sistema.ejemplo();
        while (true) {
            menu();
            if (!sc.hasNextLine()) {
                System.out.println("Fin de entrada. Sesión finalizada.");
                return;
            }
            try {
                int opcion = numero("Seleccione una opción");
                System.out.println(color("\n" + LINEA, CYAN));
                System.out.println(color("RESULTADO | Opción " + opcion, CYAN));
                System.out.println(color(LINEA, CYAN));
                switch (opcion) {
                    case 0:
                        System.out.println(color("Gracias por utilizar SIGAC-UTA.", GREEN));
                        return;

                    case 1:
                        s.registrar(estudiante());
                        break;

                    case 2:
                        int k = numero("Matricula");
                        System.out.println("Secuencial: " + s.buscar(k) + "; comparaciones: " + s.comparaciones);
                        System.out.println("ABB: " + s.buscarABB(k) + "; comparaciones: " + s.comparacionesABB());
                        break;

                    case 3:
                        s.modificar(estudiante());
                        break;

                    case 4:
                        s.eliminar(numero("Matricula"));
                        break;

                    case 5:
                        System.out.println(s.listar());
                        break;

                    case 6:
                        s.solicitar(numero("Matricula"), leer("Equipo"));
                        break;

                    case 7:
                        System.out.println(s.atender());
                        break;

                    case 8:
                        System.out.println(s.deshacer());
                        break;

                    case 9:
                        System.out.println(s.jerarquia());
                        break;

                    case 10:
                        for (String o : new String[]{"pre", "in", "pos"})
                            System.out.println(o + ": " + s.recorrido(o));
                        break;

                    case 11:
                        s.red.agregar(leer("Equipo"));
                        break;

                    case 12:
                        s.red.conectar(leer("Origen"), leer("Destino"), numero("Peso"));
                        break;

                    case 13:
                        s.red.desconectar(leer("Origen"), leer("Destino"));
                        break;

                    case 14:
                        s.red.eliminar(leer("Equipo"));
                        break;

                    case 15:
                        String a = leer("Inicio");
                        System.out.println("BFS: " + s.red.bfs(a) + "\nDFS: " + s.red.dfs(a) + "\nNo alcanzables: " + s.red.noAlcanzables(a));
                        break;

                    case 16:
                        System.out.println(s.red.mostrar());
                        break;

                    case 17:
                        s.social.agregar(leer("Usuario"));
                        break;

                    case 18:
                        s.social.conectar(leer("Usuario"), leer("Amigo"), 1);
                        break;

                    case 19:
                        System.out.println(s.recomendar(leer("Usuario")));
                        break;

                    case 20:
                        Pruebas.main(new String[0]);
                        break;

                    case 21:
                        s.social.desconectar(leer("Usuario"), leer("Amigo"));
                        break;

                    default:
                        throw new IllegalArgumentException("Seleccione una opción del menú.");

                }
                System.out.println(color("[OK] Operación completada.", GREEN));
            } catch (AssertionError e) {
                System.out.println(color("[ERROR] Prueba fallida: " + e.getMessage(), RED));
            } catch (NumberFormatException e) {
                System.out.println(color("[ERROR] Ingrese un número entero válido.", RED));
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(color("[ERROR] " + e.getMessage(), RED));
            } catch (java.util.NoSuchElementException e) {
                System.out.println("Fin de entrada. Operación interrumpida.");
                return;
            }
            System.out.print("\nPresione ENTER para volver al menú...");
            if (!sc.hasNextLine()) {
                System.out.println("Fin de entrada. Sesión finalizada.");
                return;
            }
            sc.nextLine();
        }
    }
}
