package me.theoria.metrik.service;

import me.theoria.metrik.dto.AnalyticsOverviewDto;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsService {

    public AnalyticsOverviewDto getOverview() {
        return new AnalyticsOverviewDto(
                125450.75,
                1842,
                5620,
                68.14
        );
    }

}
