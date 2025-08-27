package lab1;

public class CheckingAccount extends Account implements IAccountActivity{
	private double overDraftAmount;
	
	public double getOverDraftAmount()
	{
		return overDraftAmount;
	}
	
	public CheckingAccount(int id, double balance, double intRate, double overDraftAmount)
	{
		super(id, balance, intRate);
	}
	
	public void setOverDraftAmount(double overDraftAmount) {
		this.overDraftAmount = overDraftAmount;
	}
	
	public void ShowInformation() {
		System.out.println("For a checking Account: ");
		System.out.println("This is a checking account.");
		System.out.println("Account ID: " +getId());
		System.out.println("Date Created: " + getDateCreated());
		System.out.println("Current Balance: " +getBalance());
		System.out.println("Annual interest rate: " +getAnnualInterestRate());
		System.out.println("Monthly Interest rate: " +getMonthlyInterestRate());
		System.out.println("OverDraft Limit: " +getOverDraftAmount());
	}

	@Override
	public double getMonthlyInterestRate() {
		return getAnnualInterestRate() / (12 * 100);
	}

	@Override
	public double getMonthlyInterestAmount() {
		return getBalance() * getMonthlyInterestRate();
	}

	@Override
	public void withdraw(double amount) {
		if (amount> 0 && amount <= getBalance()) {
			//setBalance(getBalance()) -= amount;
			setBalance(getBalance()-amount);
        } else {
            System.out.println("Insufficient balance.");
        }
	}

	@Override
	public void deposit(double amount) {
		if (amount > 0) {
			setBalance(getBalance()+amount);
            //balance += amount;
        }
        else
        {
        	System.out.println("Invalid amount");
        }
	}
}