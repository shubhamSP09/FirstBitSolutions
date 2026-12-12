
class BankAccount
{
    long accountNumber;
    String holderName;
    double currentBalance;
    double interestRate;

    BankAccount()
    {
        accountNumber = 0;
        holderName = "Unknown";
        currentBalance = 0;
        interestRate = 0;
    }

    BankAccount(long accountNumber, String holderName,
                double currentBalance, double interestRate)
    {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.currentBalance = currentBalance;
        this.interestRate = interestRate;
    }

    void setAccountNumber(long accountNumber)
    {
        this.accountNumber = accountNumber;
    }

    long getAccountNumber()
    {
        return accountNumber;
    }

    void setHolderName(String holderName)
    {
        this.holderName = holderName;
    }

    String getHolderName()
    {
        return holderName;
    }

    void setCurrentBalance(double currentBalance)
    {
        this.currentBalance = currentBalance;
    }

    double getCurrentBalance()
    {
        return currentBalance;
    }

    void setInterestRate(double interestRate)
    {
        this.interestRate = interestRate;
    }

    double getInterestRate()
    {
        return interestRate;
    }

    void display()
    {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Current Balance: " + currentBalance);
        System.out.println("Interest Rate: " + interestRate);
    }

    public String toString()
    {
        return accountNumber + " " + holderName + " "
                + currentBalance + " " + interestRate;
    }
}

class Test8
{
    public static void main(String args[])
    {
        BankAccount b1 = new BankAccount();
        BankAccount b2 = new BankAccount(
                123456789, "Rahul", 50000, 7.5);

        b1.setAccountNumber(987654321);
        b1.setHolderName("Amit");
        b1.setCurrentBalance(75000);
        b1.setInterestRate(8.0);

        b1.display();
        System.out.println(b2);

        System.out.println("Hashcode: " + b1.hashCode());
        System.out.println("Hashcode: " + b2.hashCode());
    }
}
