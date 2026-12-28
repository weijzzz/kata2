package software.ulpgc.katas.infrastructure.adapters;

import software.ulpgc.katas.application.domain.PlatformStats;
import software.ulpgc.katas.application.domain.Summary;
import software.ulpgc.katas.application.ports.SummaryWriter;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class TextSummaryWriter implements SummaryWriter {
    private static final Locale SPANISH = Locale.of("es", "ES");

    @Override
    public void write(Summary summary, OutputStream output) throws IOException {
        output.write(format(summary).getBytes(StandardCharsets.UTF_8));
        output.flush();
    }

    private String format(Summary summary) {
        StringBuilder text = new StringBuilder("Resumen por plataforma\n");
        for (PlatformStats stats : summary.platforms()) {
            text.append(String.format(SPANISH, "%-15s juegos: %2d   media: %.1f\n",
                    stats.platform(), stats.games(), stats.averageScore()));
        }
        text.append("Total de juegos: ").append(summary.totalGames()).append("\n");
        text.append("Filas descartadas: ").append(summary.discardedRows()).append("\n");
        return text.toString();
    }
}