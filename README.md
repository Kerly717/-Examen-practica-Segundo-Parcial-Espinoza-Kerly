# SIGAC-UTA
Sistema Inteligente de Gestión Académica y Conectividad — Estructura de Datos.

Responsable de la entrega individual: Kerly Espinoza.

## Ejecución (JDK 17 o superior)
Desde la raíz en PowerShell:
```powershell
$archivos = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -Xlint:all --release 17 -d out $archivos
java -cp out app.Main
java -cp out pruebas.Pruebas
```
En macOS/Linux:
```bash
javac -encoding UTF-8 -Xlint:all --release 17 -d out $(find src -name '*.java')
java -cp out app.Main
java -cp out pruebas.Pruebas
```
En VS Code abrir la carpeta y ejecutar Main.java con Extension Pack for Java. El menú inicia con el caso obligatorio; opción 20 ejecuta pruebas independientes sin alterar la sesión.

## Diseño
- modelo: Estudiante inmutable; estructuras: vector dinámico, lista simple, pila, cola, ABB, árbol general y grafo de adyacencia manuales.
- servicios: Sistema sincroniza vector, lista, ABB y jerarquía; las solicitudes verifican matrícula y equipo. Si una referencia desaparece, la solicitud se cancela al atenderla. Un equipo recreado tiene una versión distinta y no reactiva solicitudes anteriores.
- app: menú de consola; pruebas: verificaciones ejecutables sin dependencias.
- El grafo de laboratorio es dirigido, siguiendo las flechas del enunciado. Pesos positivos de ejemplo 1,2,1,3; BFS y DFS ignoran pesos. Vecinos en orden de inserción. La red social es no dirigida; empate alfabético.
- ABB: al eliminar con dos hijos se sustituye por el sucesor inorden (mínimo del subárbol derecho). Deshacer restaura los datos, no necesariamente la forma del ABB ni la posición original en la lista.
- Datos en memoria; nombres de estudiantes y pesos son datos ilustrativos. La jerarquía usa UTA/FISEI y carreras ingresadas. Usuarios sociales independientes de las matrículas.

## Complejidad temporal
| Operación | Costo | Motivo |
|---|---|---|
| Búsqueda secuencial | O(n) | Recorre vector |
| Búsqueda/ eliminación ABB | O(h) | Altura h; peor O(n), balanceado O(log n) |
| Recorrido ABB | O(n) | Visita cada nodo |
| Insertar vector | O(1) amortizado | Duplica capacidad |
| Pila push/pop, cola add/poll | O(1) | Extremos de lista |
| BFS/DFS | O(V² + VE) cota superior | Búsqueda lineal de vértices y visitados; no se afirma O(V+E) para esta implementación |
| Eliminar vértice | O(V+E) | Inspección de aristas y desplazamiento de vectores |

| Recomendación | O(d² + d²k + k²(V+d²)) cota conservadora | Exploración, búsquedas lineales y selección repetida; d grado máximo, k candidatos |
| Registrar/eliminar en Sistema | O(n²) peor caso | Búsquedas lineales y reconstrucción de jerarquía; con pocas carreras y estudiantes por carrera acotados el costo puede ser menor |

La reconstrucción de jerarquía añade costo a las operaciones CRUD integradas; las complejidades anteriores describen las operaciones individuales.

El ABB y DFS son iterativos; un ABB degenerado conserva costo lineal por operación. Los datos iniciales no entran al historial; modificar conserva la posición y la forma del ABB. En Windows puede utilizarse `chcp 65001` antes de ejecutar.

## Demostración
Ejecutar opción 20. Para demostración manual: 10, eliminar 30 (4), 10, solicitar tres equipos (6), atender tres veces (7), registrar 90 (1), deshacer dos veces (8), BFS desde PC1 (15), recomendar Ana (19), desconectar SW1/SRV1 (13), repetir 15.

## Verificación
74 pruebas automatizadas aprobadas. Consultar `docs/matriz-pruebas.md` y `docs/resultados-pruebas.txt`. Las capturas de la ejecución local y los commits reales siguen pendientes.


## Evidencias visuales

[Resultados de ejecución ilustrados](docs/evidencias.md). Imágenes renderizadas de salidas reales; GitHub pendiente.
