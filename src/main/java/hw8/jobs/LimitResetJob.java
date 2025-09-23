package hw8.jobs;

import hw8.config.AppSettings;
import hw8.entity.Limit;
import hw8.repository.LimitRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Slf4j
public class LimitResetJob {

    private final LimitRepository limitRepository;
    private final AppSettings appSettings;

    @Scheduled(cron = "${settings.reset-schedule}")
    @Transactional
    public void reset() {
        int page = 0;
        int size = 10;
        Sort sort = Sort.by(Sort.Direction.ASC, "clientId");
        Page<Limit> limitsPage;
        do {
            Pageable pageable = PageRequest.of(page, size, sort);
            limitsPage = limitRepository.findAll(pageable);
            for (Limit limit : limitsPage.getContent()) {
                limit.setClientLimit(appSettings.getDefaultLimit());
            }
            page++;
        } while (limitsPage.hasNext());
    }
}
