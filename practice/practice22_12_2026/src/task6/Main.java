import java.util.Scanner;

interface Payable {
    int cost();
}

interface UrgentPayable extends Payable {
    int surcharge();
}

class StandardService implements Payable {
    private int base;

    StandardService(int base) {
        this.base = base;
    }

    @Override
    public int cost() {
        return base;
    }
}

class UrgentService implements UrgentPayable {
    private int base;

    UrgentService(int base) {
        this.base = base;
    }

    @Override
    public int surcharge() {
        return 500;
    }

    @Override
    public int cost() {
        return base + surcharge();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String type = in.next();
        int base = in.nextInt();

        if (type.equals("S")) {
            Payable service = new StandardService(base);
            System.out.println(service.cost());
        } else {
            UrgentPayable service = new UrgentService(base);
            System.out.println(service.cost() + " " + service.surcharge());
        }
    }
}