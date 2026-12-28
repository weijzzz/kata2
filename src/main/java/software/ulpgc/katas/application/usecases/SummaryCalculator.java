package software.ulpgc.katas.application.usecases;

import software.ulpgc.katas.application.domain.LoadResult;
import software.ulpgc.katas.application.domain.PlatformStats;
import software.ulpgc.katas.application.domain.Summary;
import software.ulpgc.katas.application.domain.VideoGame;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toList;

public class SummaryCalculator {
    public Summary calculate(LoadResult data) {
        Map<String, List<VideoGame>> byPlatform = data.games().stream()
                .collect(groupingBy(VideoGame::platform, TreeMap::new, toList()));
        List<PlatformStats> platforms = byPlatform.entrySet().stream()
                .map(entry -> statsOf(entry.getKey(), entry.getValue()))
                .toList();
        return new Summary(platforms, data.games().size(), data.errors().size());
    }

    private PlatformStats statsOf(String platform, List<VideoGame> games) {
        double average = games.stream()
                .mapToInt(VideoGame::score)
                .average()
                .orElse(0);
        return new PlatformStats(platform, games.size(), average);
    }
}