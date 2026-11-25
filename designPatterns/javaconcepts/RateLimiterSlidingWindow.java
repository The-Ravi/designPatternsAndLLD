package javaconcepts;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class RateLimiterSlidingWindow {
    private final int maxRequests;

    private long windowMiliSec;

    private final ConcurrentHashMap<String, Deque<Long>> requests = new ConcurrentHashMap<>();

    RateLimiterSlidingWindow(int max, long wms) {
        this.maxRequests = max;
        this.windowMiliSec = wms;
    }

    public Boolean allowRequest(String clientId) {

        Deque<Long> timestamp = requests.computeIfAbsent(clientId, id -> new ArrayDeque());

        synchronized (timestamp) {

            long currentTimestamp = System.currentTimeMillis();

            long windowStart = currentTimestamp - windowMiliSec;

            // remove older timestamp

            while (!timestamp.isEmpty() && timestamp.peekFirst() <= windowStart) {

                timestamp.pollFirst();

            }

            // check if the number of requests in the current window exceeds the limit
            if (timestamp.size() >= maxRequests) {

                return false;
            }

            timestamp.addLast(currentTimestamp);

            return true;

        }

    }

}
