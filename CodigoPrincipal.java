package POOudemy.ExercicioPoo2;

import java.util.Scanner;

public class CodigoPrincipal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter account number: ");
        int number = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter account name: ");
        String name = sc.nextLine();

        Bank b1 = new Bank(number, name);

        System.out.println("Is there na initial deposit (y/n)? ");
        String user = sc.nextLine();
        if(user.equals("y")){
            System.out.println("Enter initial deposit value: ");
            double enter = sc.nextDouble();
            b1.setBalance(enter);
            b1.Accountdata();
        } else if (user.equals("n")){
            b1.Accountdata();
        }else{
            System.out.println("Invalid");
        }

        System.out.println("Enter a deposit value: ");
        double deposit = sc.nextDouble();
        b1.deposit(deposit);
        b1.Accountdata();

        System.out.println("Enter a withdraw value: ");
        double withdraw = sc.nextDouble();
        b1.withdraw(withdraw);
        b1.Accountdata();

        sc.close();


    }
}
