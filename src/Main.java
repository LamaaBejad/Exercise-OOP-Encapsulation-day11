import org.example.Account;
import org.example.Employee;

public class Main {
    public static void main(String[] args) {

        System.out.println("========== Bank Accounts ==========");
        Account a1 = new Account("ACC-1001", "Lama", 250000);
        Account a2 = new Account("ACC-1002", "Sara");
        System.out.println(a1);
        System.out.println(a2);

        System.out.println("\n--- Credit 75,000 to Lama ---");
        System.out.println("New balance: " + a1.credit(75000));

        System.out.println("\n--- Debit 40,000 from Lama ---");
        System.out.println("New balance: " + a1.debit(40000));

        System.out.println("\n--- Transfer 120,000 from Lama to Sara ---");
        a1.transferTo(a2, 120000);
        System.out.println("Lama balance: " + a1.getBalance());
        System.out.println("Sara balance: " + a2.getBalance());

        System.out.println("\n--- Try to debit 900,000 from Lama ---");
        System.out.println("Balance: " + a1.debit(900000));

        System.out.println("\n--- Try to transfer 500,000 from Sara to Lama ---");
        System.out.println("Balance: " + a2.transferTo(a1, 500000));

        System.out.println("\nFinal accounts:");
        System.out.println(a1);
        System.out.println(a2);

        System.out.println("\n========== Employees ==========");
        Employee e1 = new Employee("EMP-501", "Noura", 18500);
        Employee e2 = new Employee("EMP-502", "Reem", 24000);
        System.out.println(e1);
        System.out.println(e2);

        System.out.println("\n--- Annual salaries ---");
        System.out.println(e1.getName() + " annual salary: " + e1.getAnnualSalary());
        System.out.println(e2.getName() + " annual salary: " + e2.getAnnualSalary());

        System.out.println("\n--- Raise Noura by 15% and Reem by 10% ---");
        System.out.println(e1.getName() + " new monthly salary: " + e1.raisedSalary(15));
        System.out.println(e2.getName() + " new monthly salary: " + e2.raisedSalary(10));

        System.out.println("\n--- New annual salaries ---");
        System.out.println(e1.getName() + " annual salary: " + e1.getAnnualSalary());
        System.out.println(e2.getName() + " annual salary: " + e2.getAnnualSalary());

        System.out.println("\nFinal employees:");
        System.out.println(e1);
        System.out.println(e2);
    }
}