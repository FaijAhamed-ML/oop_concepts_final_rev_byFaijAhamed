package finalmockV2.q3;

public class BankAccunt {
    private double balance;

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("You can't procede....");
        }
    }
}
