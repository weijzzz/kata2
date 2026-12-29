# Kata 2 - Entrada, salida y carga de datos

## Objetivo
Leer videojuegos de un CSV desde un `InputStream`, convertir cada fila en un objeto
y escribir en un `OutputStream` la puntuación media por plataforma.

## Requisitos
- JDK 25 o superior.
- JUnit, solo para las pruebas (lo descarga Maven).
- Conexión a Internet para el ejemplo que lee desde una URL.

## Ejecución
Abrir el proyecto en IntelliJ y ejecutar `Main`, o desde la terminal:

```
javac -encoding UTF-8 -d out -sourcepath src/main/java src/main/java/software/ulpgc/katas/Main.java
java -cp out software.ulpgc.katas.Main
```

Ejemplo de salida:

```
Fichero data/videojuegos.csv -> consola
PC: 91.0
PlayStation 4: 93.0
Switch: 92.3
Xbox Series X: 89.5
URL -> fichero resumen.txt
Resumen guardado en resumen.txt
Fichero data/videojuegos_con_errores.csv -> consola
Error: fila no válida: Fila incompleta;PC;2020
Fichero data/no_existe.csv -> consola
Error: no existe el fichero data/no_existe.csv
```

## Clases principales
- `VideoGame`: una fila del CSV.
- `VideoGameLoader`: interfaz de carga desde un `InputStream`.
- `CsvVideoGameLoader`: lee el formato CSV.
- `SummaryCalculator`: calcula la media por plataforma.
- `SummaryWriter`: escribe el resumen en un `OutputStream`.
- `Main`: abre los streams y une las piezas.

## Pruebas
`MainTest` comprueba: fichero correcto, lectura desde una URL, ruta inexistente,
fichero vacío, fila mal formada y filas reordenadas.

## Repeticiones
La rama `main` contiene la versión final. El código de cada repetición está en su
etiqueta (`rep1`, `rep2`, `rep3`).
- Rep 1: entrada desde fichero y memoria, salida a consola y fichero.
- Rep 2: entrada desde fichero y recurso local, salida a consola y memoria.
  La estructura es más sencilla que en la primera.
- Rep 3: entrada desde fichero y URL, salida a consola y fichero.

## Vídeo
Pendiente.