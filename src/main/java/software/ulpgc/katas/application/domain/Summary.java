package software.ulpgc.katas.application.domain;

import java.util.List;

public record Summary(List<PlatformStats> platforms, int totalGames, int discardedRows) {
    public Summary {
        platforms = List.copyOf(platforms);
    }
}