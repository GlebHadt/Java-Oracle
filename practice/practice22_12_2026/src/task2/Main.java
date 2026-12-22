import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] readings = new int[n];
        for (int i = 0; i < n; i++) {
            readings[i] = in.nextInt();
        }

        int min = readings[0];
        int max = readings[0];
        int posCount = 0;
        int sum = 0;

        for (int val : readings) {
            if (val < min) min = val;
            if (val > max) max = val;
            if (val > 0) posCount++;
            sum += val;
        }

        System.out.println(min + " " + max + " " + posCount + " " + sum);
    }
}
