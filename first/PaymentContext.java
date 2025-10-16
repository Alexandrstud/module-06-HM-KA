package m6.hm.first;

import java.util.Objects;

public class PaymentContext {
    private IPaymentStrategy strategy;

    public PaymentContext() { }

    public PaymentContext(IPaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(IPaymentStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "strategy required");
    }

    public PaymentResult executePayment(PaymentDetails details) {
        if (strategy == null) {
            return PaymentResult.failure("Payment strategy not set");
        }
        try {
            return strategy.pay(details);
        } catch (InvalidPaymentDataException e) {
            return PaymentResult.failure("Invalid payment data: " + e.getMessage());
        } catch (Exception e) {
            return PaymentResult.failure("Unexpected error: " + e.getMessage());
        }
    }
}