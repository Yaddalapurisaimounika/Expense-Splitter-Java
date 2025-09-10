import java.util.*;

class ExpenseSplitter {
    private List<Person> persons = new ArrayList<>();
    private List<Expense> expenses = new ArrayList<>();

    public void addPerson(String name) {
        persons.add(new Person(name));
    }

    public void addExpense(String paidBy, double amount) {
        expenses.add(new Expense(paidBy, amount));
    }

    public void calculateBalances() {
        int n = persons.size();
        if (n == 0) {
            System.out.println("No members in the group.");
            return;
        }

        double total = 0;
        for (Expense e : expenses) {
            total += e.amount;
        }

        double share = total / n;

        Map<String, Double> balanceMap = new HashMap<>();
        for (Person p : persons) {
            balanceMap.put(p.name, 0.0);
        }
        for (Expense e : expenses) {
            balanceMap.put(e.paidBy, balanceMap.get(e.paidBy) + e.amount);
        }

        System.out.println("\n--- Final Balances ---");
        for (Person p : persons) {
            double balance = balanceMap.get(p.name) - share;
            if (balance > 0) {
                System.out.println(p.name + " should receive " + balance);
            } else if (balance < 0) {
                System.out.println(p.name + " should pay " + Math.abs(balance));
            } else {
                System.out.println(p.name + " is settled up.");
            }
        }
    }
}
