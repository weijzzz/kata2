package software.ulpgc.katas;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        fileToConsole("data/videojuegos.csv");
        resourceToMemory("/muestra.csv");
        fileToConsole("data/videojuegos_con_errores.csv");
        fileToConsole("data/no_existe.csv");
    }

    private static void fileToConsole(String path) {
        System.out.println("Fichero " + path + " -> consola");
        try (InputStream input = Files.newInputStream(Path.of(path))) {
            process(input, System.out);
        } catch (NoSuchFileException e) {
            System.out.println("Error: no existe el fichero " + path);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void resourceToMemory(String name) throws IOException {
        System.out.println("Recurso " + name + " -> memoria");
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (InputStream input = Main.class.getResourceAsStream(name)) {
            process(input, output);
        }
        System.out.print(output.toString(StandardCharsets.UTF_8));
    }

    static void process(InputStream input, OutputStream output) throws IOException {
        VideoGameLoader loader = new CsvVideoGameLoader();
        SummaryCalculator calculator = new SummaryCalculator();
        SummaryWriter writer = new SummaryWriter();
        writer.write(calculator.averageByPlatform(loader.load(input)), output);
    }
}
