package willydekeyser.youtube_statistics_part03.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import willydekeyser.youtube_statistics_part03.model.Statistics;
import willydekeyser.youtube_statistics_part03.model.Video;
import willydekeyser.youtube_statistics_part03.model.dto.YouTubeVideoApiResponse;
import willydekeyser.youtube_statistics_part03.repository.YouTubeStatisticsRepository;
import willydekeyser.youtube_statistics_part03.service.YouTubeService;

import java.util.List;

@RestController
public class YouTubeController {

    private final YouTubeService youTubeService;

    public YouTubeController(YouTubeService youTubeService) {
        this.youTubeService = youTubeService;
    }

    @GetMapping("/api/video-info")
    public List<YouTubeVideoApiResponse.VideoItem.Statistics> getVideoInfo(@RequestParam String videoId) {
        return youTubeService.getVideoStatistics(videoId);
    }
}
