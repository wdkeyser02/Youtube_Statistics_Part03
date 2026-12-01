package willydekeyser.youtube_statistics_part03;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;
import willydekeyser.youtube_statistics_part03.mapper.VideoMapper;
import willydekeyser.youtube_statistics_part03.model.dto.YouTubeVideoApiResponse;
import willydekeyser.youtube_statistics_part03.repository.YouTubeStatisticsRepository;
import willydekeyser.youtube_statistics_part03.service.YouTubeService;

@SpringBootApplication
@EnableScheduling
public class YoutubeStatisticsPart03Application {

	@Value("${youtube.api.video1.id}")
	private String apiVideo1Id;
	@Value("${youtube.api.video2.id}")
	private String apiVideo2Id;
	@Value("${youtube.api.video3.id}")
	private String apiVideo3Id;

	private final YouTubeService youTubeService;
	private final YouTubeStatisticsRepository youTubeStatisticsRepository;
	private final VideoMapper videoMapper;

    public YoutubeStatisticsPart03Application(YouTubeService youTubeService, YouTubeStatisticsRepository youTubeStatisticsRepository, VideoMapper videoMapper) {
        this.youTubeService = youTubeService;
        this.youTubeStatisticsRepository = youTubeStatisticsRepository;
        this.videoMapper = videoMapper;
    }

    static void main(String[] args) {
		SpringApplication.run(YoutubeStatisticsPart03Application.class, args);
	}

	@Bean
    CommandLineRunner runner() {
		return _ -> {
			//IO.println("CommandLineRunner running in the YoutubeStatisticsPart03Application...");
			if (!youTubeStatisticsRepository.existsByVideoid(apiVideo1Id)) {
				YouTubeVideoApiResponse.VideoItem response1 = youTubeService.getVideoDetails(apiVideo1Id);
				youTubeStatisticsRepository.save(videoMapper.Dto_to_Video_OnStartup(response1));
			}
			if (!youTubeStatisticsRepository.existsByVideoid(apiVideo2Id)) {
				YouTubeVideoApiResponse.VideoItem response2 = youTubeService.getVideoDetails(apiVideo2Id);
				youTubeStatisticsRepository.save(videoMapper.Dto_to_Video_OnStartup(response2));
			}
			if (!youTubeStatisticsRepository.existsByVideoid(apiVideo3Id)) {
				YouTubeVideoApiResponse.VideoItem response3 = youTubeService.getVideoDetails(apiVideo3Id);
				youTubeStatisticsRepository.save(videoMapper.Dto_to_Video_OnStartup(response3));
			}
		};
	}

}
