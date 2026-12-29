package software.ulpgc.katas;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class SummaryCalculator {
    public Map<String, Double> averageByPlatform(List<VideoGame> games) {
        return games.stream().collect(Collectors.groupingBy(
                VideoGame::platform, TreeMap::new, Collectors.averagingInt(VideoGame::score)));
    }
}
