package me.theoria.metrik.dto;

public record AnalyticsOverviewDto (
    double totalRevenue,
    int totalOrders,
    int unitsSold,
    double averageOrderValue

) {

}
