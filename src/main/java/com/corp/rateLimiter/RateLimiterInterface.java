package com.corp.rateLimiter;

public interface RateLimiterInterface
{
    public boolean allow(String userId);
}
