# Smart Scheduler

Armando J. Rodríguez 

Smart Scheduler es un programa  que genera horarios académicos válidos utilizando backtracking recursivo. El proyecto
permite practicar decisiones recursivas, comprobación de restricciones, retroceso, poda de ramas y análisis de complejidad.
Todas las cuales son conceptos importantes para el curso de analisis de algoritmos. 

## Requisitos y ejecución

Se utiliza Java 21 (JDK 21 o posterior) con los comandos `javac` y `java` disponibles en la terminal.

Abre la terminal en la raíz del proyecto, donde están las carpetas `src/`, `tests/` y `data/`. Puedes copiar el mismo bloque en PowerShell, CMD o la terminal de macOS y Linux.

```sh
javac -encoding UTF-8 -d out src/CSVReader.java src/Main.java src/Scheduler.java src/Section.java tests/Tests.java
java -cp out Tests
java -cp out Main
```

El primer bloque compila el proyecto, el segundo bloque ejecuta las cinco pruebas y el ultimo bloque abre el menú principal del programa. Desde el menú, 
escribe el número y presiona Enter.

- **1** para ejecutar los datos base (hacer el backtracking y buscar los horarios posibles).
- **2** para ejecutar el caso sin solución.
- **3** para volver a ejecutar las cinco pruebas.
- **0** para salir.

## Organización

| Archivo | Función |
| --- | --- |
| `src/Main.java` | Menú, ejecución e impresión de resultados. |
| `src/Section.java` | Datos de cada sección y comparación de intervalos. |
| `src/CSVReader.java` | Lectura del CSV y agrupación de las secciones por curso. |
| `src/Scheduler.java` | Backtracking con función `promising`, contadores y resultados. |
| `tests/Tests.java` | Cinco pruebas obligatorias y verificación de los horarios mostrados. |
| `data/` | CSV original con cuatro files para casos de prueba adicionales. |

## Formato de datos

```csv
curso,seccion,dias,inicio,fin
COMP3010,010,LW,08:00,09:15
```

Días: L (lunes), M (martes), W (miércoles), J (jueves), V (viernes).
Las horas deben estar en formato de 24 horas HH:MM, con dos dígitos para horas y minutos. Se asume que los datos siguen las convenciones del proyecto (intervalos positivos dentro de un día, secciones distintas y campos sin comas internas). El lector agrupa las filas por código de curso sin perder el orden original y conserva los ceros iniciales de las secciones.

El archivo `smart_scheduler_ejemplo.csv` es el CSV original proporcionado. El archivo `smart_scheduler_sin_solucion.csv` se creó basado en el ejemplo provisto. Los otros tres CSV corresponden a los casos bordes que pueden ocurrir dada las especificaciones del programa.

## Funcionamiento

`CSVReader` usa un `LinkedHashMap<String, List<Section>>` para agrupar las secciones, LinkedHashMap es un mapa hash que mantiene el orden en que sus llaves fueron insertadas. `Scheduler` convierte sus valores en una lista para acceder al curso correspondiente por índice.

En cada nivel del backtracking se intenta una sección del próximo curso. La función `promising` verifica que no tenga conflictos con las secciones seleccionadas. Si es compatible, se añade a la lista del horario parcial y continuamos por el arbol recursivamente. Al regresar se elimina la última sección para explorar otra opción. Al llegar al final de los cursos se cuenta una solución. Se exploran todas las soluciones pero solo se guardan las primeras cinco que se consiguen.

Dos secciones tienen conflicto cuando comparten al menos un día y se cumple `inicioA < finB` e `inicioB < finA`. Se utiliza `String.compareTo` porque el formato HH:MM tiene un ancho fijo. Dos reuniones consecutivas no se solapan.

- Opciones intentadas: cantidad de secciones candidatas evaluadas, incluyendo las que se rechazan.
- Podas por conflicto: cantidad de candidatas rechazadas por incompatibilidad con el horario parcial. No representa el número total de combinaciones completas descartadas.

## Muestra de salida

Ejemplo de una de las ejecuciones con los datos base:

```text
Datos: 5 cursos, 15 secciones
Horarios validos: 52

Horario 1:
  COMP3010-010      LW    08:00-09:15
  MATE3171-020      MJ    10:30-11:45
  FISI3171-020      LW    10:00-11:15
  INGL3102-030      V     10:00-12:30
  QUIM3131-010      LW    13:30-14:45

Horario 2:
  COMP3010-010      LW    08:00-09:15
  MATE3171-020      MJ    10:30-11:45
  FISI3171-020      LW    10:00-11:15
  INGL3102-030      V     10:00-12:30
  QUIM3131-020      MJ    08:00-09:15

Horario 3:
  COMP3010-010      LW    08:00-09:15
  MATE3171-020      MJ    10:30-11:45
  FISI3171-030      MJ    13:00-14:15
  INGL3102-030      V     10:00-12:30
  QUIM3131-010      LW    13:30-14:45

Horario 4:
  COMP3010-010      LW    08:00-09:15
  MATE3171-020      MJ    10:30-11:45
  FISI3171-030      MJ    13:00-14:15
  INGL3102-030      V     10:00-12:30
  QUIM3131-020      MJ    08:00-09:15

Horario 5:
  COMP3010-010      LW    08:00-09:15
  MATE3171-030      LW    11:00-12:15
  FISI3171-010      MJ    09:30-10:45
  INGL3102-020      MJ    11:00-12:15
  QUIM3131-010      LW    13:30-14:45

Opciones intentadas: 177
Podas por conflicto: 67
```

## Pruebas

Salida real de `java -cp out Tests`:

```text
[OK] Datos base: 52 soluciones, 177 intentos, 67 podas
[OK] Sin solucion: 0 soluciones, 2 intentos, 1 podas
[OK] Intervalos consecutivos: 1 soluciones, 2 intentos, 0 podas
[OK] Dias distintos: 1 soluciones, 2 intentos, 0 podas
[OK] Solapamiento parcial: 0 soluciones, 2 intentos, 1 podas
5 de 5 pruebas aprobadas.
```

Las pruebas comprueban los conteos esperados, como el hecho de que no se repitan los horarios mostrados, que se seleccione exactamente una sección por curso o que todas las secciones provengan de los datos. También utilizan una matriz semanal de minutos como comprobación independiente de que los horarios mostrados no tienen conflictos. La matriz solo se usa en las pruebas, en el algoritmo principal se utiliza comparación de intervalos.

