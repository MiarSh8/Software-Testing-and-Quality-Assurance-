// الاسم: ميار حازم محمد شحادة
//الرقم الجامعي: 220222624 
package ProjectA;

public class BankAccount {

    private Money balance;
    private Customer customer;

    BankAccount(String accNumber, double balance) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
    
    public String getCustomerCity() {
        return customer.getCity();
    }

    public void addInterest(double rate) {
        Money interest = balance.multiply(rate / 100);
        balance = balance.add(interest);
    }

    Object getAccountNumber() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
