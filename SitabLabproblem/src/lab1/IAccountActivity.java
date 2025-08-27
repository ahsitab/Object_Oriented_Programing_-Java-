package lab1;

public interface IAccountActivity {
	public abstract double getMonthlyInterestRate(); 

    public abstract double getMonthlyInterestAmount();

    public abstract void withdraw(double amount);

    public abstract void deposit(double amount);
}