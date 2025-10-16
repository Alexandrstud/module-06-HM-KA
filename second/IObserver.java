package m6.hm.second;

public interface IObserver {
    String getName();
    void update(String currency, double rate);
}