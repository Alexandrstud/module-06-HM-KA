package m6.hm.second;

public class ThresholdAlertObserver implements IObserver {
    private final String name;
    private final String watchedCurrency;
    private final double threshold;
    private final boolean alertIfAbove;

    public ThresholdAlertObserver(String name, String watchedCurrency, double threshold, boolean alertIfAbove) {
        this.name = name;
        this.watchedCurrency = watchedCurrency == null ? null : watchedCurrency.toUpperCase();
        this.threshold = threshold;
        this.alertIfAbove = alertIfAbove;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void update(String currency, double rate) {
        if (watchedCurrency != null && !watchedCurrency.equals(currency)) return;
        boolean triggered = alertIfAbove ? rate >= threshold : rate <= threshold;
        if (triggered) {
            String condition = alertIfAbove ? "above or equal" : "below or equal";
            System.out.printf("[%s] ALERT %s: %s %s %.4f (threshold %.4f)%n",
                    Thread.currentThread().getName(), name, currency, condition, rate, threshold);
        } else {
            System.out.printf("[%s] %s checked %s: %.4f (no alert)%n",
                    Thread.currentThread().getName(), name, currency, rate);
        }
    }
}