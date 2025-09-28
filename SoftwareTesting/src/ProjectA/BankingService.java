// الاسم: ميار حازم محمد شحادة
//الرقم الجامعي: 220222624 
package ProjectA;

public class BankingService {

    private BankAccount[] accounts;
    private static final int MAX_ACCOUNTS = 100;
    private static final int MAX_TRANSFER_AMOUNT = 1000000;

    public BankingService() {
        accounts = new BankAccount[MAX_ACCOUNTS];
    }

    public void transfer(String fromAcc, String toAcc, int amount) {
        if (fromAcc == null || toAcc == null) {
            throw new IllegalArgumentException("Account numbers cannot be null");
        }
        if (amount <= 0 || amount > MAX_TRANSFER_AMOUNT) {
            throw new IllegalArgumentException("Invalid transfer amount");
        }
        BankAccount from = findAccount(fromAcc);
        BankAccount to = findAccount(toAcc);
        if (from == null || to == null) {
            throw new IllegalArgumentException("One or both accounts not found");
        }
        
    }

    public void processLargeTransfer(String fromAcc, String toAcc, int amount) {
        if (amount > Integer.MAX_VALUE / 100) {
            throw new IllegalArgumentException("Amount too large");
        }
        long total = (long) amount * 100L;
        if (total > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Calculated amount exceeds maximum");
        }
        transfer(fromAcc, toAcc, (int) total);
    }

    public BankAccount createAccount(String accNumber, double balance) {
        if (accNumber == null || accNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be null or empty");
        }
        return new BankAccount(accNumber, balance);
    }

    private BankAccount findAccount(String accNumber) {
        for (BankAccount acc : accounts) {
            if (acc != null && acc.getAccountNumber().equals(accNumber)) {
                return acc;
            }
        }
        return null;
    }
}
