# Matriz de pruebas

| ID | Caso | Tipo | Esperado | Obtenido | Estado |
|---|---|---|---|---|---|
| 1 | Inorden | Normal | [20, 30, 40, 50, 60, 70, 80] | [20, 30, 40, 50, 60, 70, 80] | OK |
| 2 | Preorden | Normal | [50, 30, 20, 40, 70, 60, 80] | [50, 30, 20, 40, 70, 60, 80] | OK |
| 3 | Posorden | Normal | [20, 40, 30, 60, 80, 70, 50] | [20, 40, 30, 60, 80, 70, 50] | OK |
| 4 | Eliminar dos hijos | Normal | [20, 40, 50, 60, 70, 80] | [20, 40, 50, 60, 70, 80] | OK |
| 5 | Ausente | Normal | true | true | OK |
| 6 | FIFO 1 | Normal | 50 -> PC1 | 50 -> PC1 | OK |
| 7 | FIFO 2 | Normal | 70 -> PC2 | 70 -> PC2 | OK |
| 8 | FIFO 3 | Normal | 20 -> PC3 | 20 -> PC3 | OK |
| 9 | Cola vacia | Errónea | Excepcion controlada | No hay solicitudes pendientes | OK |
| 10 | LIFO 1 | Normal | true | true | OK |
| 11 | LIFO 2 | Normal | true | true | OK |
| 12 | BFS | Normal | [PC1, SW1, PC3, SRV1, PC2] | [PC1, SW1, PC3, SRV1, PC2] | OK |
| 13 | DFS | Normal | [PC1, SW1, SRV1, PC2, PC3] | [PC1, SW1, SRV1, PC2, PC3] | OK |
| 14 | Aislado | Normal | [PC4] | [PC4] | OK |
| 15 | Recomendaciones | Normal | [Diego (2 en com?n), Elena (1 en com?n)] | [Diego (2 en com?n), Elena (1 en com?n)] | OK |
| 16 | Conectividad actualizada | Normal | [SRV1, PC2, PC4] | [SRV1, PC2, PC4] | OK |
| 17 | Aristas entrantes eliminadas | Normal | [PC3] | [PC3] | OK |
| 18 | Duplicado | Errónea | Excepcion controlada | Nulo o matricula duplicada | OK |
| 19 | Nulo | Errónea | Excepcion controlada | Nulo o matricula duplicada | OK |
| 20 | Matricula inexistente | Errónea | Excepcion controlada | Matricula inexistente | OK |
| 21 | Equipo inexistente | Errónea | Excepcion controlada | Vertice inexistente: X | OK |
| 22 | Solicitud invalida | Errónea | Excepcion controlada | Estudiante o equipo inexistente | OK |
| 23 | Pila vacia | Errónea | Excepcion controlada | No hay operaciones para deshacer | OK |
| 24 | ABB vacio | Normal | [] | [] | OK |
| 25 | Modificar sincronizado | Normal | Nuevo | Nuevo | OK |
| 26 | Jerarquia sincronizada | Normal | true | true | OK |
| 27 | Deshacer modificacion | Normal | Estudiante 50 | Estudiante 50 | OK |
| 28 | Comparacion ABB menor | Normal | true | true | OK |
| 29 | Eliminar hoja | Normal | [20, 30, 50] | [20, 30, 50] | OK |
| 30 | Eliminar un hijo | Normal | [20, 50] | [20, 50] | OK |
| 31 | Eliminar raiz | Normal | [20] | [20] | OK |
| 32 | Eliminar ultimo nodo | Normal | [] | [] | OK |
| 33 | ABB inexistente | Errónea | Excepcion controlada | Matr?cula inexistente | OK |
| 34 | Recorrido invalido | Errónea | Excepcion controlada | Recorrido inv?lido | OK |
| 35 | Matricula negativa | Errónea | Excepcion controlada | Estudiante invalido | OK |
| 36 | Nombre nulo | Errónea | Excepcion controlada | Estudiante invalido | OK |
| 37 | Equipo duplicado | Errónea | Excepcion controlada | ID invalido o duplicado | OK |
| 38 | Equipo nulo | Errónea | Excepcion controlada | ID invalido o duplicado | OK |
| 39 | Peso invalido | Errónea | Excepcion controlada | Conexion invalida o duplicada | OK |
| 40 | Arista duplicada | Errónea | Excepcion controlada | Conexion invalida o duplicada | OK |
| 41 | Arista inexistente | Errónea | Excepcion controlada | Conexion inexistente | OK |
| 42 | BFS ciclo | Normal | [PC1, SW1, PC3, SRV1, PC2] | [PC1, SW1, PC3, SRV1, PC2] | OK |
| 43 | DFS ciclo | Normal | [PC1, SW1, SRV1, PC2, PC3] | [PC1, SW1, SRV1, PC2, PC3] | OK |
| 44 | Sin recomendaciones | Normal | [] | [] | OK |
| 45 | Excluir amigo directo | Normal | [Elena (1 en com?n)] | [Elena (1 en com?n)] | OK |
| 46 | Empate alfabetico | Normal | [Elena (1 en com?n), Fabio (1 en com?n)] | [Elena (1 en com?n), Fabio (1 en com?n)] | OK |
| 47 | Solicitud cancelada | Normal | Solicitud cancelada por referencia eliminada: 50 -> PC1 | Solicitud cancelada por referencia eliminada: 50 -> PC1 | OK |
| 48 | Expansion vector | Extrema | 99 | 99 | OK |
| 49 | Desplazamiento vector | Normal | 1 | 1 | OK |
| 50 | Lista reutilizada | Normal | 2 | 2 | OK |
| 51 | Historial inicial limpio | Errónea | Excepcion controlada | No hay operaciones para deshacer | OK |
| 52 | Modificar conserva ABB | Normal | [50, 30, 20, 40, 70, 60, 80] | [50, 30, 20, 40, 70, 60, 80] | OK |
| 53 | Modificar conserva lista | Normal | [50 - Editado (Software), 30 - Estudiante 30 (Software), 70 - Estudiante 70 (Telecomunicaciones), 20 - Estudiante 20 (Software), 40 - Estudiante 40 (Software), 60 - Estudiante 60 (Telecomunicaciones), 80 - Estudiante 80 (Telecomunicaciones)] | [50 - Editado (Software), 30 - Estudiante 30 (Software), 70 - Estudiante 70 (Telecomunicaciones), 20 - Estudiante 20 (Software), 40 - Estudiante 40 (Software), 60 - Estudiante 60 (Telecomunicaciones), 80 - Estudiante 80 (Telecomunicaciones)] | OK |
| 54 | Modificar conserva vector | Normal | [50 - Editado (Software), 30 - Estudiante 30 (Software), 70 - Estudiante 70 (Telecomunicaciones), 20 - Estudiante 20 (Software), 40 - Estudiante 40 (Software), 60 - Estudiante 60 (Telecomunicaciones), 80 - Estudiante 80 (Telecomunicaciones)] | [50 - Editado (Software), 30 - Estudiante 30 (Software), 70 - Estudiante 70 (Telecomunicaciones), 20 - Estudiante 20 (Software), 40 - Estudiante 40 (Software), 60 - Estudiante 60 (Telecomunicaciones), 80 - Estudiante 80 (Telecomunicaciones)] | OK |
| 55 | Deshacer conserva ABB | Normal | [50, 30, 20, 40, 70, 60, 80] | [50, 30, 20, 40, 70, 60, 80] | OK |
| 56 | Deshacer conserva lista | Normal | [50 - Estudiante 50 (Software), 30 - Estudiante 30 (Software), 70 - Estudiante 70 (Telecomunicaciones), 20 - Estudiante 20 (Software), 40 - Estudiante 40 (Software), 60 - Estudiante 60 (Telecomunicaciones), 80 - Estudiante 80 (Telecomunicaciones)] | [50 - Estudiante 50 (Software), 30 - Estudiante 30 (Software), 70 - Estudiante 70 (Telecomunicaciones), 20 - Estudiante 20 (Software), 40 - Estudiante 40 (Software), 60 - Estudiante 60 (Telecomunicaciones), 80 - Estudiante 80 (Telecomunicaciones)] | OK |
| 57 | Sucesor preorden | Normal | [50, 40, 20, 70, 60, 80] | [50, 40, 20, 70, 60, 80] | OK |
| 58 | Modificar inexistente | Errónea | Excepcion controlada | Matr?cula inexistente | OK |
| 59 | Modificar nulo | Errónea | Excepcion controlada | Dato nulo | OK |
| 60 | Recomendar inexistente | Errónea | Excepcion controlada | Vertice inexistente: X | OK |
| 61 | Recomendar nulo | Errónea | Excepcion controlada | Vertice inexistente: null | OK |
| 62 | Auto conexi?n | Errónea | Excepcion controlada | Conexion invalida o duplicada | OK |
| 63 | Conectar inexistente | Errónea | Excepcion controlada | Vertice inexistente: X | OK |
| 64 | Amistad inexistente | Errónea | Excepcion controlada | Vertice inexistente: X | OK |
| 65 | Solicitud equipo nulo | Errónea | Excepcion controlada | Estudiante o equipo inexistente | OK |
| 66 | BFS aislado | Normal | [PC4] | [PC4] | OK |
| 67 | BFS sumidero | Normal | [PC2] | [PC2] | OK |
| 68 | Arista inversa | Errónea | Excepcion controlada | Conexion inexistente | OK |
| 69 | Buscar negativo | Errónea | Excepcion controlada | Matr?cula inv?lida | OK |
| 70 | Equipo recreado | Normal | Solicitud cancelada por referencia eliminada: 20 -> PC2 | Solicitud cancelada por referencia eliminada: 20 -> PC2 | OK |
| 71 | ABB degenerado 20000 | Extrema | 20000 | 20000 | OK |
| 72 | ABB posorden extremo | Extrema | 20000 | 20000 | OK |
| 73 | ABB eliminar extremo | Extrema | 19999 | 19999 | OK |
| 74 | DFS cadena 20000 | Extrema | 20000 | 20000 | OK |
