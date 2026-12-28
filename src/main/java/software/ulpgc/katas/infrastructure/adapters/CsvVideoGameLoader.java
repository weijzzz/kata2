package software.ulpgc.katas.infrastructure.adapters;

import software.ulpgc.katas.application.domain.LoadResult;
import software.ulpgc.katas.application.domain.VideoGame;
import software.ulpgc.katas.application.ports.VideoGameLoader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvVideoGameLoader implements VideoGameLoader {
    private static final String HEADER = "title;platform;year;score";
    private static final String SEPARATOR = ";";
    private static final int COLUMNS = 4;

    @Override
    public LoadResult load(InputStream input) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));
        List<VideoGame> games = new ArrayList<>();
        List<String> errors = new ArrayList<>();
        String header = reader.readLine();
        if (header == null) {
            return new LoadResult(games, errors);
        }
        if (!header.equals(HEADER)) {
            throw new IOException("la cabecera no es válida: " + header);
        }
        int lineNumber = 1;
        String line;
        while ((line = reader.readLine()) != null) {
            lineNumber++;
            if (line.isBlank()) {
                continue;
            }
            try {
                games.add(parse(line));
            } catch (IllegalArgumentException e) {
                errors.add("línea " + lineNumber + ": " + e.getMessage());
            }
        }
        return new LoadResult(games, errors);
    }

    private VideoGame parse(String line) {
        String[] fields = line.split(SEPARATOR, -1);
        if (fields.length != COLUMNS) {
            throw new IllegalArgumentException("se esperaban " + COLUMNS + " columnas y hay " + fields.length);
        }
        return new VideoGame(
                fields[0].trim(),
                fields[1].trim(),
                toInt(fields[2], "year"),
                toInt(fields[3], "score"));
    }

    private int toInt(String text, String column) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("la columna " + column + " no es un número: " + text);
        }
    }
}