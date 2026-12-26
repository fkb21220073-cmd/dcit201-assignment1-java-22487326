//NAME: FREDERICK KWAKU BOADU ID: 22487326  Q1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {

        System.out.println("=== Creating Two Wallets ===");

        MoMoWallet Frank = new MoMoWallet("Mr.Frank", "0293282982", "4321");

        MoMoWallet kwaku = new MoMoWallet("Kwaku Boateng", "0559876543", "4321");
        System.out.println(Frank);
        System.out.println(kwaku);

        System.out.println("\n=Deposits that are valid and invalid===");

        System.out.println("Frank deposits GHS 6000.00: " + Frank.deposit(6000.00));

        System.out.println("Frank deposits GHS -50.00: " + Frank.deposit(-50.00));

        System.out.println("Frank deposits GHS 0.00: " + Frank.deposit(0.00));



        System.out.println("\n=== 2. Withdrawal with Wrong PIN ===");

        System.out.println("Withdraw GHS 200 with wrong PIN '0000': " + Frank.withdraw(200.00, "0000"));

        System.out.println("\n=== 3. Successful Withdrawal ===");

        System.out.println("Withdraw GHS 1500 with correct PIN '1234': " + Frank.withdraw(1500.00, "1234"));

        System.out.println("\n=== 4. Transfer Between Wallets ===");
        System.out.println("Frank transfers GHS 2000 to Kwaku: " + Frank.transfer(kwaku, 2000.00, "1234"));

        System.out.println("Frank transfers to self (should fail): " + Frank.transfer(Frank, 100.00, "1234"));

        System.out.println("\n=== 5. Withdrawal Larger Than Balance ===");
        System.out.println("Kwaku tries to withdraw GHS 5000 (balance is 2000): " + kwaku.withdraw(5000.00, "4321"));

        System.out.println("\n=== 6. Withdrawal Breaking Daily Limit ===");
       

        System.out.println("Frank tries to withdraw GHS 1600 (total today would be 5100): " + Frank.withdraw(1600.00, "1234"));

        System.out.println("\n=== 7. PIN Change ===");

        System.out.println("Change PIN with wrong old PIN: " + Frank.changePin("9999", "5678"));

        System.out.println("Change PIN to invalid 3-digit PIN: " + Frank.changePin("1234", "567"));

        System.out.println("Change PIN from '1234' to '5678': " + Frank.changePin("1234", "5678"));

        System.out.println("Withdraw GHS 100 using new PIN '5678': " + Frank.withdraw(100.00, "5678"));

        System.out.println("\n=== 8. Invalid Phone Number Caught ===");

        try {
            MoMoWallet badWallet = new MoMoWallet("Kofi Owusu", "12345", "1111");

            System.out.println(badWallet);

        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        System.out.println("\n=== Final Wallet States ===");
        
        System.out.println(Frank + " | Transactions: " + Frank.getTransactionCount());

        System.out.println(kwaku + " | Transactions: " + kwaku.getTransactionCount());
    }
}