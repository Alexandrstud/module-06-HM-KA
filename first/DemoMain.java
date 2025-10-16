package m6.hm.first;

import java.math.BigDecimal;
import java.util.Scanner;

public class DemoMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PaymentContext ctx = new PaymentContext();

        System.out.println("=== Payment Strategy Demo ===");

        outer:
        while (true) {
            System.out.println("\nChoose payment method:");
            System.out.println("1) Card");
            System.out.println("2) PayPal");
            System.out.println("3) Crypto");
            System.out.println("4) Exit");
            System.out.print("Your choice: ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": {
                        System.out.print("Amount (e.g., 12.34): ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Currency (e.g., USD): ");
                        String curr = sc.nextLine().trim();

                        System.out.print("Card number: ");
                        String number = sc.nextLine().trim();
                        System.out.print("Card holder: ");
                        String holder = sc.nextLine().trim();
                        System.out.print("Expiry (MM/YY): ");
                        String expiry = sc.nextLine().trim();
                        System.out.print("CVV: ");
                        String cvv = sc.nextLine().trim();

                        PaymentDetails details = new PaymentDetails.Builder(amt, curr)
                                .withCard(number, holder, expiry, cvv)
                                .withDescription("Card payment via CLI")
                                .build();

                        ctx.setStrategy(new CardPaymentStrategy());
                        PaymentResult res = ctx.executePayment(details);
                        printResult(res);
                        break;
                    }
                    case "2": {
                        System.out.print("Amount (e.g., 50.00): ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Currency: ");
                        String curr = sc.nextLine().trim();
                        System.out.print("PayPal email: ");
                        String email = sc.nextLine().trim();

                        PaymentDetails details = new PaymentDetails.Builder(amt, curr)
                                .withPayPal(email)
                                .withDescription("PayPal payment via CLI")
                                .build();

                        ctx.setStrategy(new PayPalPaymentStrategy());
                        PaymentResult res = ctx.executePayment(details);
                        printResult(res);
                        break;
                    }
                    case "3": {
                        System.out.print("Amount (e.g., 0.005): ");
                        BigDecimal amt = new BigDecimal(sc.nextLine().trim());
                        System.out.print("Currency (fiat currency): ");
                        String curr = sc.nextLine().trim();
                        System.out.print("Crypto symbol (e.g., BTC): ");
                        String crypto = sc.nextLine().trim();
                        System.out.print("Wallet address: ");
                        String wallet = sc.nextLine().trim();

                        PaymentDetails details = new PaymentDetails.Builder(amt, curr)
                                .withCrypto(wallet, crypto)
                                .withDescription("Crypto payment via CLI")
                                .build();

                        ctx.setStrategy(new CryptoPaymentStrategy());
                        PaymentResult res = ctx.executePayment(details);
                        printResult(res);
                        break;
                    }
                    case "4":
                        break outer;
                    default:
                        System.out.println("Unknown choice");
                }
            } catch (NumberFormatException nfe) {
                System.out.println("Invalid number format: " + nfe.getMessage());
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }

        System.out.println("Exiting demo.");
    }

    private static void printResult(PaymentResult res) {
        if (res.isSuccess()) {
            System.out.println("Payment succeeded: " + res.getMessage());
            res.getTransactionId().ifPresent(tx -> System.out.println("Transaction id: " + tx));
        } else {
            System.out.println("Payment failed: " + res.getMessage());
        }
    }
}