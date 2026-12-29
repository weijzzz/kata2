package software.ulpgc.katas;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class Main {
    private static final String URL = "https://raw.githubusercontent.com/weijzzz/kata2/main/data/videojuegos.csv";

    public static void main(String[] args) {
        fileToConsole("data/videojuegos.csv");
        urlToFile(URL, "resumen.txt");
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

    private static void urlToFile(String url, String path) {
        System.out.println("URL -> fichero " + path);
        try (InputStream input = URI.create(url).toURL().openStream();
             OutputStream output = Files.newOutputStream(Path.of(path))) {
            process(input, output);
            System.out.println("Resumen guardado en " + path);
        } catch (IOException e) {
            System.out.println("Error al leer la URL: " + e.getMessage());
        }
    }

    static void process(InputStream input, OutputStream output) throws IOException {
        VideoGameLoader loader = new CsvVideoGameLoader();
        SummaryCalculator calculator = new SummaryCalculator();
        SummaryWriter writer = new SummaryWriter();
        writer.write(calculator.averageByPlatform(loader.load(input)), output);
    }
}