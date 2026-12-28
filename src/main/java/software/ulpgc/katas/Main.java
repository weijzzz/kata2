package software.ulpgc.katas;

import software.ulpgc.katas.application.domain.LoadResult;
import software.ulpgc.katas.application.ports.SummaryWriter;
import software.ulpgc.katas.application.ports.VideoGameLoader;
import software.ulpgc.katas.application.usecases.SummaryCalculator;
import software.ulpgc.katas.infrastructure.adapters.CsvVideoGameLoader;
import software.ulpgc.katas.infrastructure.adapters.TextSummaryWriter;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class Main {
    private static final String IN_MEMORY = """
            title;platform;year;score
            Tetris;Game Boy;1989;90
            Super Mario Land;Game Boy;1989;80
            Hades;PC;2020;93
            """;

    private static final VideoGameLoader loader = new CsvVideoGameLoader();
    private static final SummaryCalculator calculator = new SummaryCalculator();
    private static final SummaryWriter writer = new TextSummaryWriter();

    static void main() {
        fileToConsole(Path.of("data/videojuegos.csv"));
        memoryToFile(Path.of("resumen.txt"));
        fileToConsole(Path.of("data/videojuegos_con_errores.csv"));
        fileToConsole(Path.of("data/no_existe.csv"));
    }

    private static void fileToConsole(Path path) {
        System.out.println("--- Fichero " + path.getFileName() + " -> consola ---");
        try (InputStream input = Files.newInputStream(path)) {
            LoadResult data = loader.load(input);
            data.errors().forEach(error -> System.out.println("Aviso, " + error));
            writer.write(calculator.calculate(data), System.out);
        } catch (NoSuchFileException e) {
            System.out.println("Error controlado: no existe el fichero " + e.getFile());
        } catch (IOException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }

    private static void memoryToFile(Path path) {
        System.out.println("--- Memoria -> fichero ---");
        try (InputStream input = new ByteArrayInputStream(IN_MEMORY.getBytes(StandardCharsets.UTF_8));
             OutputStream output = Files.newOutputStream(path)) {
            LoadResult data = loader.load(input);
            data.errors().forEach(error -> System.out.println("Aviso, " + error));
            writer.write(calculator.calculate(data), output);
            System.out.println("Resumen guardado en " + path);
        } catch (IOException e) {
            System.out.println("Error controlado: " + e.getMessage());
        }
    }
}