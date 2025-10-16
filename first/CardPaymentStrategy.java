package m6.hm.first;

import java.math.BigDecimal;
import java.util.UUID;

public class CardPaymentStrategy implements IPaymentStrategy {

    @Override
    public PaymentResult pay(PaymentDetails details) throws InvalidPaymentDataException {
        validate(details);
        BigDecimal feePercent = new BigDecimal("0.015");
        BigDecimal fee = details.getAmount().multiply(feePercent);
        BigDecimal charged = details.getAmount().add(fee);
        simulateNetworkLatency();
        String tx = "CARD-" + UUID.randomUUID().toString();
        String msg = String.format("Charged %s %s (including fee %s). Card transaction id: %s",
                charged.toPlainString(), details.getCurrency(), fee.toPlainString(), tx);
        return PaymentResult.success(tx, msg);
    }

    private void validate(PaymentDetails d) throws InvalidPaymentDataException {
        if (d.getCardNumber() == null || d.getCardNumber().trim().isEmpty())
            throw new InvalidPaymentDataException("Card number required for card payment");
        if (d.getCardHolder() == null || d.getCardHolder().trim().isEmpty())
            throw new InvalidPaymentDataException("Card holder required");
        if (d.getCardExpiry() == null || d.getCardExpiry().trim().isEmpty())
            throw new InvalidPaymentDataException("Card expiry required");
        if (d.getCardCvv() == null || d.getCardCvv().trim().isEmpty())
            throw new InvalidPaymentDataException("Card CVV required");
        String num = d.getCardNumber().replaceAll("\\s+", "");
        if (!num.matches("\\d{13,19}"))
            throw new InvalidPaymentDataException("Card number looks invalid");
        if (!d.getCardCvv().matches("\\d{3,4}"))
            throw new InvalidPaymentDataException("CVV looks invalid");
        if (!d.getCardExpiry().matches("(0[1-9]|1[0-2])\\/\\d{2}"))
            throw new InvalidPaymentDataException("Expiry date format must be MM/YY");
    }

    private void simulateNetworkLatency() {
        try { Thread.sleep(200); } catch (InterruptedException ignored) { Thread.currentThread().interrupt(); }
    }
}