package me.theoria.metrik.service;

import me.theoria.metrik.dto.AnalyticsOverviewDto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AnalyticsServiceTest {

    @Test
    void getOverviewReturnsExpectedAnalytics()
    {
        // Arrange
        AnalyticsService analyticsService = new AnalyticsService();

        // Act
        AnalyticsOverviewDto result = analyticsService.getOverview();

        // Assert
        assertEquals(125450.75, result.totalRevenue());
        assertEquals(1842, result.totalOrders());
        assertEquals(5620, result.unitsSold());
        assertEquals(68.14, result.averageOrderValue());
    }

}