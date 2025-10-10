package com.example.tests.wex;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RateLimiterService {
    private final RateLimiterWindow rateLimiterWindow;

    public RateLimiterService(RateLimiterWindow rateLimiterWindow) {
        this.rateLimiterWindow = rateLimiterWindow;
    }

    public boolean allowRequest(String userId, long timestampInMilliseconds) {
        log.info("Request {} starting ...", userId);
        if (!rateLimiterWindow.isValidRequestTime(userId, timestampInMilliseconds)) {
            return false;
        }
        if (!rateLimiterWindow.isValidRequestQuota(userId, timestampInMilliseconds)) {
            return false;
        }
        return true;
    }

}
