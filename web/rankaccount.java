class BankAccount{
    private String name,accType;
    private int accNo;
    private double balance;
    public void intial (String name, int accNo, string accType, double balance){
        this.name = name;
        this.accNo = accNo;
        this.accType = accType;
        this.balance = balance;
    }
    public void deposit(double amount){
        balance = balance + amount;
    }
    system.out.println("Deposited: " + amount);
}
public void withdraw(double amount){
    if (balance < amount){
        system.out.println("withdrawn:"+ amount):

    }
}
public void display(){
    system.out.println("account Holder:" + name +"(" + accType + ")");
    system.out.println("Account No :"+ accNo +" (Balance: " + balance);
}
}
Public class BankAccountTest{
    public static void main(String[] args){
        BankAccount account = new BankAccount();
        account.intial("John Doe", 123456, "Savings", 1000.0);
        account.display();
        account.deposit(500.0);
        account.display();
        account.withdraw(200.0);
        account.display();
    }
}