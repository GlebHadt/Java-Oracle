import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

class Product {
    private int id;
    private String name;
    private int price;

    Product(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    int getPrice() {
        return price;
    }
}

class Catalog {
    List<Product> products = new ArrayList<>();

    void addProduct(Product p) {
        products.add(p);
    }

    Product findProduct(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    boolean removeProduct(int id) {
        Product p = findProduct(id);
        if (p != null) {
            products.remove(p);
            return true;
        }
        return false;
    }

    void printProducts() {
        if (products.isEmpty()) {
            System.out.println("EMPTY");
            return;
        }
        for (Product p : products) {
            System.out.println(p.getId() + " " + p.getName() + " " + p.getPrice());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Catalog catalog = new Catalog();

        for (int i = 0; i < n; i++) {
            String cmd = in.next();
            if (cmd.equals("ADD")) {
                int id = in.nextInt();
                String name = in.next();
                int price = in.nextInt();
                catalog.addProduct(new Product(id, name, price));
                System.out.println("ADDED");
            } else if (cmd.equals("FIND")) {
                int id = in.nextInt();
                Product p = catalog.findProduct(id);
                if (p != null) {
                    System.out.println(p.getId() + " " + p.getName() + " " + p.getPrice());
                } else {
                    System.out.println("NOT_FOUND");
                }
            } else if (cmd.equals("REMOVE")) {
                int id = in.nextInt();
                System.out.println(catalog.removeProduct(id) ? "REMOVED" : "NOT_FOUND");
            } else if (cmd.equals("LIST")) {
                catalog.printProducts();
            }
        }
    }
}
