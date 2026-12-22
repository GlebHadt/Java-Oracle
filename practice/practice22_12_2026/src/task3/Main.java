import java.util.Scanner;

public class Main {
    static boolean isValid(String name) {
        if (name.length() < 4 || name.length() > 12) {
            return false;
        }
        if (!Character.isLetter(name.charAt(0))) {
            return false;
        }
        for (int i = 0; i < name.length(); i++) {
            if (Character.isDigit(name.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String name = in.next();
        System.out.println(isValid(name) ? "VALID" : "INVALID");
    }
}
