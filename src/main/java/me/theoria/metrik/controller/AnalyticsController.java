package me.theoria.metrik.controller;

import me.theoria.metrik.dto.AnalyticsOverviewDto;
import me.theoria.metrik.service.AnalyticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/api/v1/analytics/overview")
    public AnalyticsOverviewDto getAnalyticsOverview() {
        return analyticsService.getOverview();
    }

}
