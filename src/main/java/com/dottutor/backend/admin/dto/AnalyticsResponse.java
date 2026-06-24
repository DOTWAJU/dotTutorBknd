package com.dottutor.backend.admin.dto;

public record AnalyticsResponse(
        long totalStudents,
        long totalTutors,
        long pendingTutors,
        long totalBookings,
        long totalTickets,
        double totalRevenue) {
}
