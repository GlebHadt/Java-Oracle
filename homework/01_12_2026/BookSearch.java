
void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Количество книг: ");
    int n = scanner.nextInt();

    int[] books = new int[n];

    System.out.println("Номера книг:");

    for (int i = 0; i < n; i++) {
        books[i] = scanner.nextInt();
    }

    System.out.print("Список: ");

    for (int i = 0; i < n; i++) {
        System.out.print(books[i]);

        if (i < n - 1) {
            System.out.print(", ");
        }
    }

    System.out.println();

    System.out.print("Искомый номер: ");
    int search = scanner.nextInt();

    int found = -1;

    for (int i = 0; i < n; i++) {
        if (books[i] == search) {
            found = i;
            break;
        }
    }

    if (found != -1) {
        System.out.println("Первое совпадение: позиция " + (found + 1));
        System.out.println("Индекс: " + found);
    } else {
        System.out.println("Книга не найдена");
    }
}
