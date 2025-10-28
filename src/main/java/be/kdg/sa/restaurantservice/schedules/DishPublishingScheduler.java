package be.kdg.sa.restaurantservice.schedules;

import be.kdg.sa.restaurantservice.application.DishService;
import be.kdg.sa.restaurantservice.domain.dishDraft.DishDraft;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class DishPublishingScheduler {

    private final DishService dishService;

    public DishPublishingScheduler(DishService dishService) {
        this.dishService = dishService;
    }

    @Scheduled(fixedRate = 60000)
    public void publishScheduledDrafts() {
        List<DishDraft> draftsToPublish = dishService.getScheduledDraftsBefore(LocalDateTime.now());
        for (DishDraft draft : draftsToPublish) {
            dishService.publishDraft(draft.getId());
        }
    }
}
