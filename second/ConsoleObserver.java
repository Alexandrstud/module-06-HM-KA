package m6.hm.second;

public class ConsoleObserver implements IObserver {
    private final String name;

    public ConsoleObserver(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void update(String currency, double rate) {
        System.out.printf("[%s] %s: %s = %.4f%n", Thread.currentThread().getName(), name, currency, rate);
    }
}