package com.corp.rateLimiter;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class RateLimiter implements RateLimiterInterface{

    Map<String,RateLimitInfo> rateLimitInfoMap = new HashMap<>();
    int windowSize = 100;

    @Override
    public boolean allow(String userId) {

        RateLimitInfo rateLimitInfo = rateLimitInfoMap.get(userId);
        Date date = new Date();
        long now = date.getTime();
        int limit = 10;
        if(rateLimitInfo == null)
        {
            rateLimitInfoMap.put(userId,new RateLimitInfo(now,1));
        }

        if(now - rateLimitInfo.windowStart >= windowSize)
        {
            rateLimitInfo.windowStart = now;
            rateLimitInfo.requestCount = 1;
            return true;
        }

        if(rateLimitInfo.requestCount < limit)
        {
            rateLimitInfo.requestCount++;
            return true;
        }
        return false;
    }
}
