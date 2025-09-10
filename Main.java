import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseSplitter splitter = new ExpenseSplitter();

        System.out.print("Enter number of participants: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of participant " + (i + 1) + ": ");
            splitter.addPerson(sc.nextLine());
        }

        System.out.print("Enter number of expenses: ");
        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            System.out.print("Enter who paid: ");
            String name = sc.nextLine();
            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();
            splitter.addExpense(name, amount);
        }

        splitter.calculateBalances();
        sc.close();
    }
}
