package m6.hm.second;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class CurrencyExchange implements ISubject {
    private final Map<String, Double> rates = new ConcurrentHashMap<>();
    private final List<IObserver> observers = new CopyOnWriteArrayList<>();

    public void setRate(String currency, double rate) {
        if (currency == null) throw new IllegalArgumentException("currency required");
        String cur = currency.toUpperCase();
        rates.put(cur, rate);
        notifyObservers(cur, rate);
    }

    public Double getRate(String currency) {
        if (currency == null) return null;
        return rates.get(currency.toUpperCase());
    }

    @Override
    public void addObserver(IObserver observer) {
        if (observer == null) throw new IllegalArgumentException("observer required");
        observers.add(observer);
        System.out.printf("Observer '%s' added%n", observer.getName());
    }

    @Override
    public void removeObserver(IObserver observer) {
        if (observer == null) return;
        boolean removed = observers.remove(observer);
        if (removed) {
            System.out.printf("Observer '%s' removed%n", observer.getName());
        }
    }

    @Override
    public void notifyObservers(String currency, double rate) {
        for (IObserver obs : observers) {
            try {
                obs.update(currency, rate);
            } catch (Exception e) {
                System.err.printf("Error notifying observer '%s': %s%n", obs.getName(), e.getMessage());
            }
        }
    }

    public Map<String, Double> snapshotRates() {
        return Map.copyOf(rates);
    }
}