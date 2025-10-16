package m6.hm.first;

import java.util.UUID;

public class PayPalPaymentStrategy implements IPaymentStrategy {

    @Override
    public PaymentResult pay(PaymentDetails details) throws InvalidPaymentDataException {
        validate(details);
        simulateNetworkLatency();
        String tx = "PAYPAL-" + UUID.randomUUID().toString();
        String msg = String.format("PayPal payment for %s %s completed. Transaction: %s (recipient: %s)",
                details.getAmount().toPlainString(), details.getCurrency(), tx, details.getPaypalEmail());
        return PaymentResult.success(tx, msg);
    }

    private void validate(PaymentDetails d) throws InvalidPaymentDataException {
        if (d.getPaypalEmail() == null || d.getPaypalEmail().trim().isEmpty())
            throw new InvalidPaymentDataException("PayPal email required for PayPal payment");
        if (!d.getPaypalEmail().matches("^[\\w-.]+@[\\w-]+\\.[\\w-.]+$"))
            throw new InvalidPaymentDataException("PayPal email looks invalid");
    }

    private void simulateNetworkLatency() {
        try { Thread.sleep(250); } catch (InterruptedException ignored) { Thread.currentThread().interrupt(); }
    }
}