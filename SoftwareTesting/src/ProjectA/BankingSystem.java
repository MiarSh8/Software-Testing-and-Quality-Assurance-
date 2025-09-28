// الاسم: ميار حازم محمد شحادة
//الرقم الجامعي: 220222624 
package ProjectA;

public class BankingSystem {
    public String getCustomerCity(String accountNumber) {
        BankAccount account = getAccount(accountNumber);
        return account.getCustomerCity();
    }

    private BankAccount getAccount(String accountNumber) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}