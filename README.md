# Kata 2 - Entrada, salida y carga de datos

## Objetivo
Leer videojuegos de un CSV desde un `InputStream`, convertir cada fila en un objeto
y escribir en un `OutputStream` la puntuación media por plataforma.

## Requisitos
- JDK 25 o superior.
- JUnit, solo para las pruebas (lo descarga Maven).

## Ejecución
Abrir el proyecto en IntelliJ y ejecutar `Main`, o desde la terminal:

```
javac -encoding UTF-8 -d out -sourcepath src/main/java src/main/java/software/ulpgc/katas/Main.java
java -cp out software.ulpgc.katas.Main
```

Ejemplo de salida:

```
Resumen por plataforma
PC              juegos:  3   media: 91,0
PlayStation 4   juegos:  2   media: 93,0
Switch          juegos:  3   media: 92,3
Xbox Series X   juegos:  2   media: 89,5
Total de juegos: 10
Filas descartadas: 0
```

## Clases principales
- `VideoGame`: una fila del CSV.
- `CsvVideoGameLoader`: lee el CSV desde un `InputStream`.
- `SummaryCalculator`: calcula la media por plataforma.
- `TextSummaryWriter`: escribe el resumen en un `OutputStream`.
- `Main`: abre los streams y une las piezas.

## Pruebas
`SummaryFlowTest` comprueba: fichero correcto, datos en memoria, salida a fichero,
ruta inexistente, fichero vacío, filas mal formadas y filas reordenadas.

## Repeticiones
- Rep 1: entrada desde fichero y memoria, salida a consola y fichero.

## Vídeo
Pendiente.