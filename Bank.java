package POOudemy.ExercicioPoo2;

public class Bank {
    private int number;
    private String name;
    private double balance;

    public Bank (int number, String name){
        this.number = number;
        this.name = name;
        this.balance = 0;
    }

    public int getNumber(){
        return number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void Accountdata(){
        System.out.println("Account data: \n" +
                "Account: "+getNumber()+" Holder: "+getName()+" Balance: $"+balance);
    }

    public double deposit(double balance){
        return this.balance +=balance;

    }

    public double withdraw(double amount){
        this.balance -= amount + 5;
        return this.balance;

    }
}
