package m6.hm.first;

import java.util.UUID;

public class CryptoPaymentStrategy implements IPaymentStrategy {

    @Override
    public PaymentResult pay(PaymentDetails details) throws InvalidPaymentDataException {
        validate(details);
        simulateNetworkLatency();
        String tx = "CRYPTO-" + UUID.randomUUID().toString();
        String msg = String.format("Crypto payment of %s %s to %s (%s). Tx: %s",
                details.getAmount().toPlainString(), details.getCurrency(),
                details.getWalletAddress(), details.getCryptoCurrency(), tx);
        return PaymentResult.success(tx, msg);
    }

    private void validate(PaymentDetails d) throws InvalidPaymentDataException {
        if (d.getWalletAddress() == null || d.getWalletAddress().trim().isEmpty())
            throw new InvalidPaymentDataException("Wallet address required for crypto payment");
        if (d.getCryptoCurrency() == null || d.getCryptoCurrency().trim().isEmpty())
            throw new InvalidPaymentDataException("Crypto currency symbol required (e.g., BTC)");
        if (!d.getWalletAddress().matches("[A-Za-z0-9]{20,100}"))
            throw new InvalidPaymentDataException("Wallet address looks invalid");
    }

    private void simulateNetworkLatency() {
        try { Thread.sleep(300); } catch (InterruptedException ignored) { Thread.currentThread().interrupt(); }
    }
}