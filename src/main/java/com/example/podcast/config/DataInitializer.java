package com.example.podcast.config;

import com.example.podcast.entity.*;
import com.example.podcast.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private final SeasonRepository seasonRepository;
    private final GuestRepository guestRepository;
    private final EpisodeRepository episodeRepository;
    private final RecordingPlanRepository recordingPlanRepository;
    private final EditingTaskRepository editingTaskRepository;
    private final SponsorSegmentRepository sponsorSegmentRepository;

    @Autowired
    public DataInitializer(SeasonRepository seasonRepository, GuestRepository guestRepository,
                          EpisodeRepository episodeRepository, RecordingPlanRepository recordingPlanRepository,
                          EditingTaskRepository editingTaskRepository, SponsorSegmentRepository sponsorSegmentRepository) {
        this.seasonRepository = seasonRepository;
        this.guestRepository = guestRepository;
        this.episodeRepository = episodeRepository;
        this.recordingPlanRepository = recordingPlanRepository;
        this.editingTaskRepository = editingTaskRepository;
        this.sponsorSegmentRepository = sponsorSegmentRepository;
    }

    @Override
    public void run(String... args) {
        if (seasonRepository.count() > 0) {
            return;
        }

        Season season1 = new Season();
        season1.setTitle("创业故事第一季");
        season1.setDescription("聆听创业者的真实故事");
        season1.setStatus("active");
        seasonRepository.save(season1);

        Season season2 = new Season();
        season2.setTitle("科技趋势第二季");
        season2.setDescription("探讨最新科技发展");
        season2.setStatus("active");
        seasonRepository.save(season2);

        Guest guest1 = new Guest();
        guest1.setName("张三");
        guest1.setEmail("zhangsan@example.com");
        guest1.setPhone("13800138001");
        guest1.setBio("连续创业者，创办过3家科技公司");
        guest1.setExpertise("创业、投资、科技");
        guestRepository.save(guest1);

        Guest guest2 = new Guest();
        guest2.setName("李四");
        guest2.setEmail("lisi@example.com");
        guest2.setPhone("13800138002");
        guest2.setBio("人工智能研究员，某高校教授");
        guest2.setExpertise("AI、机器学习、深度学习");
        guestRepository.save(guest2);

        LocalDateTime today = LocalDateTime.now();
        LocalDateTime nextWeek = today.plusDays(7);
        LocalDateTime tomorrow = today.plusDays(1);
        LocalDateTime dayAfter = today.plusDays(2);

        Episode episode1 = new Episode();
        episode1.setSeasonId(season1.getId());
        episode1.setTitle("从0到1：我的第一次创业");
        episode1.setEpisodeNumber(1);
        episode1.setDescription("张三分享他的第一次创业经历");
        episode1.setStatus("published");
        episode1.setScript("开场：大家好，欢迎来到创业故事...");
        episode1.setDuration(3600);
        episode1.setReleaseDate(today);
        episode1.setGuests(Arrays.asList(guest1));
        episodeRepository.save(episode1);

        Episode episode2 = new Episode();
        episode2.setSeasonId(season1.getId());
        episode2.setTitle("融资路上的坑与坎");
        episode2.setEpisodeNumber(2);
        episode2.setDescription("聊聊融资过程中的经验教训");
        episode2.setStatus("recording");
        episode2.setScript("开场：今天我们来聊聊融资...");
        episode2.setDuration(0);
        episode2.setGuests(Arrays.asList(guest1));
        episodeRepository.save(episode2);

        Episode episode3 = new Episode();
        episode3.setSeasonId(season2.getId());
        episode3.setTitle("AI的未来十年");
        episode3.setEpisodeNumber(1);
        episode3.setDescription("李四教授谈人工智能发展趋势");
        episode3.setStatus("editing");
        episode3.setScript("开场：欢迎来到科技趋势...");
        episode3.setDuration(3200);
        episode3.setReleaseDate(nextWeek);
        episode3.setGuests(Arrays.asList(guest2));
        episodeRepository.save(episode3);

        RecordingPlan recordingPlan1 = new RecordingPlan();
        recordingPlan1.setEpisodeId(episode2.getId());
        recordingPlan1.setTitle("第一次录制");
        recordingPlan1.setDescription("录制节目前半部分");
        recordingPlan1.setStartTime(tomorrow);
        recordingPlan1.setEndTime(tomorrow.plusHours(2));
        recordingPlan1.setLocation("录音室A");
        recordingPlan1.setStatus("scheduled");
        recordingPlanRepository.save(recordingPlan1);

        EditingTask editingTask1 = new EditingTask();
        editingTask1.setEpisodeId(episode3.getId());
        editingTask1.setTitle("初剪");
        editingTask1.setDescription("完成初步剪辑");
        editingTask1.setStatus("in_progress");
        editingTask1.setPriority("high");
        editingTask1.setDueDate(dayAfter);
        editingTask1.setAssignee("剪辑师小王");
        editingTaskRepository.save(editingTask1);

        SponsorSegment sponsorSegment1 = new SponsorSegment();
        sponsorSegment1.setEpisodeId(episode1.getId());
        sponsorSegment1.setTitle("开场广告");
        sponsorSegment1.setSponsorName("某某科技");
        sponsorSegment1.setContent("感谢某某科技对本节目的赞助...");
        sponsorSegment1.setStartTime(60);
        sponsorSegment1.setEndTime(120);
        sponsorSegment1.setStatus("confirmed");
        sponsorSegmentRepository.save(sponsorSegment1);
    }
}
