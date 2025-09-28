// الاسم: ميار حازم محمد شحادة
//الرقم الجامعي: 220222624 
package ProjectA;

public class Money {
    private final long cents;
    
    public Money(double amount) {
        this.cents = Math.round(amount * 100);
    }
    
    public Money add(Money other) {
        return new Money((this.cents + other.cents) / 100.0);
    }
    
    public Money multiply(double factor) {
        return new Money((this.cents * factor) / 100.0);
    }
    
    public double getAmount() {
        return cents / 100.0;
    }
}
//-----------------2
//public class BankAccount {
//    private Money balance;
//    
//    public void addInterest(double rate) {
//        Money interest = balance.multiply(rate / 100);
//        balance = balance.add(interest);
//    }


