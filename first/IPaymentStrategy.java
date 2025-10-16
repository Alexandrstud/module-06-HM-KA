package m6.hm.first;

import java.util.Objects;

public interface IPaymentStrategy {
    PaymentResult pay(PaymentDetails details) throws InvalidPaymentDataException;

    default String getName() {
        return this.getClass().getSimpleName();
    }
}