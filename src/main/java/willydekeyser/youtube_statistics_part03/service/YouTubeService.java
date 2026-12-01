package willydekeyser.youtube_statistics_part03.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;
import willydekeyser.youtube_statistics_part03.model.Statistics;
import willydekeyser.youtube_statistics_part03.model.Video;
import willydekeyser.youtube_statistics_part03.model.dto.YouTubeVideoApiResponse;
import willydekeyser.youtube_statistics_part03.repository.YouTubeStatisticsRepository;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.IntStream;

@Service
public class YouTubeService {

    @Value("${youtube.api.key}")
    private String apiKey; //

    @Value("${youtube.api.video.url}")
    private String apiVideoUrl; // https://www.googleapis.com/youtube/v3/videos

    private final RestClient restClient = RestClient.create();
    private final YouTubeStatisticsRepository youTubeStatisticsRepository;

    public YouTubeService(YouTubeStatisticsRepository youTubeStatisticsRepository) {

        this.youTubeStatisticsRepository = youTubeStatisticsRepository;
    }

    public YouTubeVideoApiResponse.VideoItem getVideoDetails(String videoId) {
        String url = UriComponentsBuilder.fromUriString(apiVideoUrl)
                .queryParam("part", "snippet,statistics,contentDetails")
                .queryParam("id", videoId)
                .queryParam("key", apiKey)
                .toUriString();

        YouTubeVideoApiResponse response = restClient.get()
                .uri(url)
                .retrieve()
                .body(YouTubeVideoApiResponse.class);

        if (response != null && response.items() != null && !response.items().isEmpty()) {
            return response.items().getFirst();
        }

        throw new RuntimeException("Video not found or no statistics available.");
    }

    public List<YouTubeVideoApiResponse.VideoItem.Statistics> getVideoStatistics(String videoId) {
        Video video = youTubeStatisticsRepository.findByVideoid(videoId);
        if (video == null) {
            return null;
        }
        List<Statistics> statistics = video.getStatistics();
        return statistics.stream()
                .map(stat -> new YouTubeVideoApiResponse.VideoItem.Statistics(stat.getDateTime().toString(), stat.getViewCount(),
                        stat.getLikeCount(), stat.getCommentCount()))
                .toList();
    }

    public Video getVideo(String videoId) {
        return youTubeStatisticsRepository.findByVideoid(videoId);
    }

    public List<String> getTotalLabels(Video video) {
        return video.getStatistics().stream()
                .map(stats -> stats.getDateTime().format(DateTimeFormatter.ofPattern("HH:mm")))
                .toList();
    }

    public List<String> getTotalValues(Video video) {
        return video.getStatistics().stream()
                .map(Statistics::getViewCount)
                .toList();
    }

    public List<String> getViewsLabels(Video video) {
        return video.getStatistics().stream()
                .skip(1)
                .map(stats -> stats.getDateTime().format(DateTimeFormatter.ofPattern("HH:mm")))
                .toList();
    }

    public List<String> getViewsValues(Video video) {
        return IntStream.range(1, video.getStatistics().size())
                .map(i -> Integer.parseInt(video.getStatistics().get(i).getViewCount())
                        - Integer.parseInt(video.getStatistics().get(i - 1).getViewCount()))
                .mapToObj(String::valueOf)
                .toList();
    }
}
