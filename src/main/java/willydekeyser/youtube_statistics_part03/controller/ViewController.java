package willydekeyser.youtube_statistics_part03.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import willydekeyser.youtube_statistics_part03.model.Video;
import willydekeyser.youtube_statistics_part03.service.YouTubeService;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ViewController {

    @Value("${youtube.api.video1.id}")
    private String apiVideo1Id; // vRQgnSHaGak
    @Value("${youtube.api.video2.id}")
    private String apiVideo2Id; // vRQgnSHaGak
    @Value("${youtube.api.video3.id}")
    private String apiVideo3Id; // vRQgnSHaGak

    private final YouTubeService youTubeService;

    public ViewController(YouTubeService youTubeService) {
        this.youTubeService = youTubeService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("video1", apiVideo1Id);
        model.addAttribute("video2", apiVideo2Id);
        model.addAttribute("video3", apiVideo3Id);
        return "index";
    }

    @GetMapping("/chart-data")
    public String chartData(Model model, @RequestParam(defaultValue = "total", required = false) String chartOptions) {
        List<String> labels = new ArrayList<>();
        List<String> values1 = new ArrayList<>();
        List<String> values2 = new ArrayList<>();
        List<String> values3 = new ArrayList<>();
        Video video1 = youTubeService.getVideo(apiVideo1Id);
        Video video2 = youTubeService.getVideo(apiVideo2Id);
        Video video3 = youTubeService.getVideo(apiVideo3Id);
        if (video1 != null && video2 != null && video3 != null) {
            switch (chartOptions) {
                case "total":
                    labels = youTubeService.getTotalLabels(video1);
                    values1 = youTubeService.getTotalValues(video1);
                    values2 = youTubeService.getTotalValues(video2);
                    values3 = youTubeService.getTotalValues(video3);
                    break;
                case "views":
                    labels = youTubeService.getViewsLabels(video1);
                    values1 = youTubeService.getViewsValues(video1);
                    values2 = youTubeService.getViewsValues(video2);
                    values3 = youTubeService.getViewsValues(video3);
                    break;
            }
        }
        model.addAttribute("labels", labels);
        model.addAttribute("values1", values1);
        model.addAttribute("values2", values2);
        model.addAttribute("values3", values3);
        return "chart-data";
    }
}
