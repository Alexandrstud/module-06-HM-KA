package m6.hm.second;

import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        CurrencyExchange exchange = new CurrencyExchange();

        IObserver consoleObs = new ConsoleObserver("ConsoleObserver");
        IObserver eurAlert = new ThresholdAlertObserver("EURWatcher", "EUR", 1.10, true);
        StatisticsObserver stats = new StatisticsObserver("StatsCollector");

        exchange.addObserver(consoleObs);
        exchange.addObserver(eurAlert);
        exchange.addObserver(stats);

        exchange.setRate("USD", 1.00);
        exchange.setRate("EUR", 1.05);
        exchange.setRate("JPY", 150.25);

        String[] currencies = {"USD", "EUR", "JPY"};
        Random rnd = new Random();

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        Runnable task = new Runnable() {
            int updates = 0;
            @Override
            public void run() {
                String cur = currencies[rnd.nextInt(currencies.length)];
                double base = exchange.getRate(cur) == null ? 1.0 : exchange.getRate(cur);
                double pct = (rnd.nextDouble() - 0.5) * 0.02; // +/-1%
                double newRate = Math.round((base * (1 + pct)) * 100000d) / 100000d;
                exchange.setRate(cur, newRate);
                updates++;
                if (updates >= 12) {
                    scheduler.shutdown();
                }
            }
        };

        scheduler.scheduleAtFixedRate(task, 200, 600, TimeUnit.MILLISECONDS);
        scheduler.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("\n-- Removing console observer and performing a final update --");
        exchange.removeObserver(consoleObs);
        exchange.setRate("EUR", exchange.getRate("EUR") + 0.02);

        System.out.println("\n-- Statistics snapshot --");
        stats.getCountsSnapshot().forEach((c, cnt) ->
                System.out.printf("Currency %s received %d updates by %s%n", c, cnt, stats.getName()));
    }
}