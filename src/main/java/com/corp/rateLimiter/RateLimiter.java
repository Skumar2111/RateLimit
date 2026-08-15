package com.corp.rateLimiter;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class RateLimiter implements RateLimiterInterface{

    Map<String,RateLimitInfo> rateLimitInfoMap = new HashMap<>();
    int windowSize;
    int limit;

    public RateLimiter(int windowSize, int limit) {
        this.windowSize = windowSize;
        this.limit = limit;
    }

    @Override
    public boolean allow(String userId) {

        RateLimitInfo rateLimitInfo = rateLimitInfoMap.get(userId);
        Date date = new Date();
        long now = date.getTime();

        if(rateLimitInfo == null)
        {
            rateLimitInfoMap.put(userId,new RateLimitInfo(now,1));
            return true;
        }

        else {
            if (now - rateLimitInfo.windowStart >= windowSize) {
                rateLimitInfo.windowStart = now;
                rateLimitInfo.requestCount = 1;
                return true;
            }

            if (rateLimitInfo.requestCount < limit) {
                rateLimitInfo.requestCount++;
                return true;
            }
        }
        return false;
    }
}
