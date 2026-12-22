import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int p = in.nextInt();
        int q = in.nextInt();
        int total = p * q;
        int discount = 0;
        if (total >= 1000) {
            discount = total * 10 / 100;
        }
        System.out.println(discount + " " + (total - discount));
    }
}
