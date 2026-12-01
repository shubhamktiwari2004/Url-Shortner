
package com.Url_Shortner.SnapURL.Controller;

import com.Url_Shortner.SnapURL.DTO.DashboardStatsResponse;
import com.Url_Shortner.SnapURL.Service.UrlService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    private final UrlService urlService;

    public DashboardController(UrlService urlService) {
        this.urlService = urlService;
    }

    @GetMapping("/stats")
    public DashboardStatsResponse getDashboardStats(
            Authentication authentication
    ) {
        return urlService.getDashboardStats(authentication.getName());
    }
}
