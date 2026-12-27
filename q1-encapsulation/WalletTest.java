public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 =
            new MoMoWallet("Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 =
            new MoMoWallet("Kofi Asare", "0559876543", "5678");

        // Valid deposit
        System.out.println("Valid deposit: "
                + wallet1.deposit(10000));

        // Invalid deposit
        System.out.println("Invalid deposit: "
                + wallet1.deposit(-500));

        // Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "9999"));

        // Successful withdrawal
        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        // Transfer between wallets
        System.out.println("Transfer: "
                + wallet1.transfer(wallet2, 500, "1234"));

        // Withdrawal larger than balance
        System.out.println("Withdrawal above balance: "
                + wallet1.withdraw(20000, "1234"));

        // Withdrawal exceeding daily limit
        System.out.println("Daily limit test: "
                + wallet1.withdraw(4000, "1234"));

        // Change PIN
        System.out.println("PIN changed: "
                + wallet1.changePin("1234", "4321"));

        // Test new PIN
        System.out.println("Withdrawal with new PIN: "
                + wallet1.withdraw(100, "4321"));

        // Invalid phone number
        try {
            MoMoWallet wallet3 =
                new MoMoWallet("John", "1234567890", "1111");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }

        // Display final wallet information
        System.out.println("\n--- FINAL WALLET DETAILS ---");

        System.out.println(wallet1);
        System.out.println(wallet2);

        System.out.println("Wallet 1 transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }
}
