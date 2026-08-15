package com.corp.rateLimiter;

public class RateLimitInfo {

    long windowStart;
    int requestCount;

    public RateLimitInfo(long windowStart, int requestCount) {
        this.windowStart = windowStart;
        this.requestCount = requestCount;
    }
}
