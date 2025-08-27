package lab1;

import java.util.Calendar;
public abstract class  mmmmm extends Account {
    private String creditCardNumber;
    private Calendar expiryDate;

    public mmmmm() {
        super();
        creditCardNumber = generateRandomCreditCardNumber();
        expiryDate = Calendar.getInstance();
        expiryDate.add(Calendar.YEAR, 5);
    }

    public mmmmm(int id, double balance, double annualInterestRate) {
        super(id, balance, annualInterestRate);
        creditCardNumber = generateRandomCreditCardNumber();
        expiryDate = Calendar.getInstance();
        expiryDate.add(Calendar.YEAR, 5);
    }

    public String getCreditCardNumber() {
        return creditCardNumber;
    }

    public Calendar getExpiryDate() {
        return expiryDate;
    }

    public double getCreditBalance() {
        return getBalance() * 3;
    }

    private String generateRandomCreditCardNumber() {
        return "****-****-****-****";
    }
}