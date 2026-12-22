import java.util.Scanner;

abstract class Employee {
    private String name;

    Employee(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    abstract int salary();
}

class FixedEmployee extends Employee {
    private int monthlySalary;

    FixedEmployee(String name, int monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    int salary() {
        return monthlySalary;
    }
}

class HourlyEmployee extends Employee {
    private int hours;
    private int rate;

    HourlyEmployee(String name, int hours, int rate) {
        super(name);
        this.hours = hours;
        this.rate = rate;
    }

    @Override
    int salary() {
        return hours * rate;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            String type = in.next();
            String name = in.next();
            if (type.equals("F")) {
                int salary = in.nextInt();
                employees[i] = new FixedEmployee(name, salary);
            } else {
                int hours = in.nextInt();
                int rate = in.nextInt();
                employees[i] = new HourlyEmployee(name, hours, rate);
            }
        }

        int total = 0;
        for (Employee emp : employees) {
            int s = emp.salary();
            total += s;
            System.out.println(emp.getName() + " " + s);
        }
        System.out.println("TOTAL " + total);
    }
}
