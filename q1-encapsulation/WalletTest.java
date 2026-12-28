public class WalletTest {
    public static void main(String[] args) {
        // 1. Invalid phone number caught during construction
        try {
            new MoMoWallet("Kofi Mensah", "2412345678", "1111");
            System.out.println("ERROR: Invalid phone number was not caught.");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }

        // 2. Create two valid wallets
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        // 3. Valid and invalid deposits
        System.out.println("Ama valid deposit (6000): " + ama.deposit(6000.0));
        System.out.println("Ama invalid deposit (-50): " + ama.deposit(-50.0));

        // 4. Withdrawal with a wrong PIN
        System.out.println("Ama withdraw wrong PIN (200): " + ama.withdraw(200.0, "9999"));

        // 5. Successful withdrawal
        System.out.println("Ama successful withdraw (1000): " + ama.withdraw(1000.0, "1234"));

        // 6. Transfer between wallets (counts toward Ama's daily limit)
        System.out.println("Transfer Ama -> Kwame (2500): " + ama.transfer(kwame, 2500.0, "1234"));

        // 7. Withdrawal larger than current balance
        System.out.println("Ama withdraw > balance (99999): " + ama.withdraw(99999.0, "1234"));

        // 8. Withdrawal that breaks DAILY_LIMIT (1000 + 2500 = 3500 already withdrawn today)
        System.out.println("Ama withdraw > daily limit (2000): " + ama.withdraw(2000.0, "1234"));

        // 9. PIN change
        System.out.println("Ama change PIN (1234 -> 2468): " + ama.changePin("1234", "2468"));
        System.out.println("Ama withdraw with new PIN (500): " + ama.withdraw(500.0, "2468"));

        // 10. Print both wallets at the end (uses overridden toString())
        System.out.println("\nFinal Wallet States:");
        System.out.println(ama);
        System.out.println(kwame);
    }
}