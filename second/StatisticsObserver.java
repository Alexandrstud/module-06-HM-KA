package m6.hm.second;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class StatisticsObserver implements IObserver {
    private final String name;
    private final Map<String, AtomicInteger> counts = new ConcurrentHashMap<>();

    public StatisticsObserver(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void update(String currency, double rate) {
        counts.computeIfAbsent(currency, k -> new AtomicInteger(0)).incrementAndGet();
        System.out.printf("[%s] %s recorded update for %s (total %d)%n",
                Thread.currentThread().getName(), name, currency, counts.get(currency).get());
    }

    public Map<String, Integer> getCountsSnapshot() {
        Map<String, Integer> snapshot = new ConcurrentHashMap<>();
        counts.forEach((k, v) -> snapshot.put(k, v.get()));
        return snapshot;
    }
}