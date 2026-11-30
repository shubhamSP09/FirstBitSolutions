class BankAccount {
    String name;
    int amount;
    static int interest = 7;

    public BankAccount(String name, int amount) {
        this.name = name;
        this.amount = amount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public static int getInterest() {
        return interest;
    }

    public static void setInterest(int interest) {
        BankAccount.interest = interest;
    }

    public void display(){
        System.out.println("Name : " + this.name);
        System.out.println("Amount : " + this.amount);
        System.out.println("Interest : " + interest);
    }
}

class Satic {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount("shubham", 200000);
        b1.display();
        System.out.println();
        BankAccount b2 = new BankAccount("Shyam", 2000000);
        b2.display();
        System.out.println();
        System.out.println(BankAccount.getInterest());
        BankAccount.setInterest(10);
        System.out.println(BankAccount.getInterest());
        System.out.println();
        b2.display();
        System.out.println();

    }
}