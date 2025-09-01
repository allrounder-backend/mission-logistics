package mission.model;

import java.util.Map;
import java.util.HashMap;

public class DeliveryTimeCache {
    private final Map<String, Integer> cache = new HashMap<>();

    private String makeKey(String start, String end) {
        return start + end;
    }

    public Integer getCachedTime(String start, String end) {
        return cache.get(makeKey(start, end));
    }

    public void putCachedTime(String start, String end, int time) {
        cache.put(makeKey(start, end), time);
    }
}
