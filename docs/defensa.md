# Defensa individual
1. ABB con dos hijos: buscar el mínimo del subárbol derecho, copiar su estudiante y eliminar el nodo sucesor. Así se conserva el orden.
2. BFS: la cola FIFO procesa primero los vértices descubiertos antes; marcar al encolar evita duplicados y ciclos.
3. Recomendación: explorar vecinos de amigos directos, descartar al usuario y sus amigos; contar intersección de amistades y ordenar por cantidad descendente.
4. Eliminar vértice: recorrer todos los vértices y quitar las aristas cuyo destino sea el eliminado; luego quitar el vértice y sus aristas salientes.
5. DFS: pila explícita y visitados permiten explorar una rama antes de regresar.
6. Vector y lista: el vector permite acceso por índice; la lista permite operar extremos sin desplazar elementos. El servicio mantiene ambas sincronizadas.

7. Deshacer una eliminación reinserta al estudiante como hoja (o raíz si está vacío), por lo que puede cambiar la forma del ABB. Modificar y deshacer una modificación conservan la forma.
