
package com.Url_Shortner.SnapURL.DTO;

public class DashboardStatsResponse {

    private Long totalLinks;
    private Long totalClicks;

    public DashboardStatsResponse(Long totalLinks, Long totalClicks) {
        this.totalLinks = totalLinks;
        this.totalClicks = totalClicks;
    }

    public Long getTotalLinks() {
        return totalLinks;
    }

    public Long getTotalClicks() {
        return totalClicks;
    }
}
