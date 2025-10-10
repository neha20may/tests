package com.example.tests.wex;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


@Component
@Getter
@Setter
@Slf4j
public class RateLimiterWindow {
    private Long windowNumber;
    private Long start;
    private Long end;
    private Long windowSize= 10000L;
    private Integer N=3;
    private Map<Long, Map<String, Integer>> userWindowQuota = new HashMap<>();


    public long getCurrentStart() {
        long currenTime = System.currentTimeMillis();
        log.info(" get start curren time {}", currenTime);
        //if window has moved then clear the data
        Long newWindowNumber= (currenTime / windowSize);
        if(!newWindowNumber.equals(getWindowNumber())){
            userWindowQuota.clear();
            this.windowNumber = newWindowNumber;
        }
        log.info("window number in start {}", this.windowNumber);
        long start = windowNumber * windowSize;
        return start;

    }

    public long getCurrentEnd() {
//        long currenTime = System.currentTimeMillis();
//        this.windowNumber = (currentTime / windowSize); //this was the mistake I did?
        log.info("window number in end {}", this.windowNumber);
        long end = windowNumber * windowSize + windowSize;
        return end;
    }

    public Boolean isValidRequestTime(String userId, long time){
        long start = getCurrentStart();
        long end= getCurrentEnd();
        log.info(" user request time {}, window start {} window end {}", time, start, end);
        if(time>= start  && time <= end){
            return true;
        }
        return false;
    }

    public Boolean isValidRequestQuota(String userId, long time){
        int currentQuota= getCurrentWindowQuota(userId, time);
        log.info("request {} currentQuota {} ", userId, currentQuota);
        if(currentQuota == N){
            log.info("quota full");
            return false;
        }
        updateCurrentWindowQuota(userId, time, currentQuota+1);
        return true;

    }

    private void updateCurrentWindowQuota(String userId, long time, int count) {
        Map<String, Integer> currentWindowQuota= userWindowQuota.getOrDefault(this.getWindowNumber(), new HashMap<>());
        log.info("updating quota {} for request {}", currentWindowQuota, userId);
        currentWindowQuota.put(userId, count);
        userWindowQuota.put(this.getWindowNumber(), currentWindowQuota);
    }

    private int getCurrentWindowQuota(String userId, long time) {
        Map<String, Integer> currentWindowQuota= userWindowQuota.getOrDefault(this.getWindowNumber(), new HashMap<>());
        return currentWindowQuota.getOrDefault(userId, 0);
    }

}
