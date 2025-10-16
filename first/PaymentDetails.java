package m6.hm.first;

import java.math.BigDecimal;
import java.util.Objects;

public class PaymentDetails {
    private final BigDecimal amount;
    private final String currency;

    private final String cardNumber;
    private final String cardHolder;
    private final String cardExpiry;
    private final String cardCvv;

    private final String paypalEmail;

    private final String walletAddress;
    private final String cryptoCurrency;

    private final String description;

    private PaymentDetails(Builder builder) {
        this.amount = builder.amount;
        this.currency = builder.currency;
        this.cardNumber = builder.cardNumber;
        this.cardHolder = builder.cardHolder;
        this.cardExpiry = builder.cardExpiry;
        this.cardCvv = builder.cardCvv;
        this.paypalEmail = builder.paypalEmail;
        this.walletAddress = builder.walletAddress;
        this.cryptoCurrency = builder.cryptoCurrency;
        this.description = builder.description;
    }

    public BigDecimal getAmount() { return amount; }
    public String getCurrency() { return currency; }
    public String getCardNumber() { return cardNumber; }
    public String getCardHolder() { return cardHolder; }
    public String getCardExpiry() { return cardExpiry; }
    public String getCardCvv() { return cardCvv; }
    public String getPaypalEmail() { return paypalEmail; }
    public String getWalletAddress() { return walletAddress; }
    public String getCryptoCurrency() { return cryptoCurrency; }
    public String getDescription() { return description; }

    public static class Builder {
        private final BigDecimal amount;
        private final String currency;

        private String cardNumber;
        private String cardHolder;
        private String cardExpiry;
        private String cardCvv;

        private String paypalEmail;

        private String walletAddress;
        private String cryptoCurrency;

        private String description;

        public Builder(BigDecimal amount, String currency) {
            this.amount = Objects.requireNonNull(amount, "amount required");
            this.currency = Objects.requireNonNull(currency, "currency required");
        }

        public Builder withCard(String number, String holder, String expiry, String cvv) {
            this.cardNumber = number;
            this.cardHolder = holder;
            this.cardExpiry = expiry;
            this.cardCvv = cvv;
            return this;
        }

        public Builder withPayPal(String email) {
            this.paypalEmail = email;
            return this;
        }

        public Builder withCrypto(String walletAddress, String cryptoCurrency) {
            this.walletAddress = walletAddress;
            this.cryptoCurrency = cryptoCurrency;
            return this;
        }

        public Builder withDescription(String desc) {
            this.description = desc;
            return this;
        }

        public PaymentDetails build() {
            return new PaymentDetails(this);
        }
    }
}