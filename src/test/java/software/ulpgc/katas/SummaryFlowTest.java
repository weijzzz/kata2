package software.ulpgc.katas;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.katas.application.domain.LoadResult;
import software.ulpgc.katas.application.ports.SummaryWriter;
import software.ulpgc.katas.application.ports.VideoGameLoader;
import software.ulpgc.katas.application.usecases.SummaryCalculator;
import software.ulpgc.katas.infrastructure.adapters.CsvVideoGameLoader;
import software.ulpgc.katas.infrastructure.adapters.TextSummaryWriter;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SummaryFlowTest {
    private static final String CSV = """
            title;platform;year;score
            Hades;PC;2020;93
            Pokémon Leyendas: Arceus;Switch;2022;83
            Disco Elysium;PC;2019;90
            """;

    private static final String REORDERED_CSV = """
            title;platform;year;score
            Disco Elysium;PC;2019;90
            Hades;PC;2020;93
            Pokémon Leyendas: Arceus;Switch;2022;83
            """;

    private static final String EXPECTED = """
            Resumen por plataforma
            PC              juegos:  2   media: 91,5
            Switch          juegos:  1   media: 83,0
            Total de juegos: 3
            Filas descartadas: 0
            """;

    private final VideoGameLoader loader = new CsvVideoGameLoader();
    private final SummaryCalculator calculator = new SummaryCalculator();
    private final SummaryWriter writer = new TextSummaryWriter();

    @TempDir
    Path folder;

    @Test
    @DisplayName("1. Fichero correcto")
    void correctFile() throws IOException {
        try (InputStream input = Files.newInputStream(fileWith(CSV))) {
            assertEquals(EXPECTED, summaryOf(input));
        }
    }

    @Test
    @DisplayName("2. Datos en memoria, con tildes")
    void inMemoryData() throws IOException {
        LoadResult data = loader.load(memory(CSV));
        assertEquals("Pokémon Leyendas: Arceus", data.games().get(1).title());
        assertEquals(EXPECTED, summaryOf(memory(CSV)));
    }

    @Test
    @DisplayName("3. La salida a fichero es igual que la salida a memoria")
    void fileOutput() throws IOException {
        Path report = folder.resolve("resumen.txt");
        try (OutputStream output = Files.newOutputStream(report)) {
            writer.write(calculator.calculate(loader.load(memory(CSV))), output);
        }
        assertEquals(EXPECTED, Files.readString(report));
    }

    @Test
    @DisplayName("4. Ruta inexistente")
    void missingFile() {
        assertThrows(NoSuchFileException.class,
                () -> Files.newInputStream(folder.resolve("no_existe.csv")));
    }

    @Test
    @DisplayName("5. Fichero vacío: resultado vacío, sin excepción")
    void emptyFile() throws IOException {
        LoadResult data = loader.load(memory(""));
        assertTrue(data.games().isEmpty());
        assertTrue(data.errors().isEmpty());
    }

    @Test
    @DisplayName("6. Las filas mal formadas se descartan y se explican")
    void malformedRows() throws IOException {
        LoadResult data = loader.load(memory(CSV + "Sin columnas\nTetris;Game Boy;1989;noventa\n"));
        assertEquals(3, data.games().size());
        assertEquals("línea 5: se esperaban 4 columnas y hay 1", data.errors().get(0));
        assertEquals("línea 6: la columna score no es un número: noventa", data.errors().get(1));
    }

    @Test
    @DisplayName("7. El orden de las filas no cambia el resumen")
    void reorderedRows() throws IOException {
        assertEquals(summaryOf(memory(CSV)), summaryOf(memory(REORDERED_CSV)));
    }

    @Test
    @DisplayName("8. Una cabecera desconocida se rechaza con un mensaje claro")
    void invalidHeader() {
        IOException error = assertThrows(IOException.class, () -> loader.load(memory("<html>\n")));
        assertEquals("la cabecera no es válida: <html>", error.getMessage());
    }

    private String summaryOf(InputStream input) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        writer.write(calculator.calculate(loader.load(input)), output);
        return output.toString(StandardCharsets.UTF_8);
    }

    private InputStream memory(String text) {
        return new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8));
    }

    private Path fileWith(String text) throws IOException {
        return Files.writeString(folder.resolve("videojuegos.csv"), text);
    }
}