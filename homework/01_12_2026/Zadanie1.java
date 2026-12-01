void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Количество дней: ");
    int days = scanner.nextInt();

    int[] time = new int[days];

    for (int i = 0; i < days; i++) {
        System.out.print("День " + (i + 1) + ", минуты: ");
        time[i] = scanner.nextInt();
    }

    int sum = 0;
    int max = time[0];
    int count = 0;

    for (int i = 0; i < days; i++) {
        System.out.println("День " + (i + 1) + ": " + time[i]);

        sum += time[i];

        if (time[i] > max) {
            max = time[i];
        }

        if (time[i] >= 60) {
            count++;
        }
    }

    double average = (double) sum / days;

    System.out.println("Всего минут: " + sum);
    System.out.printf("Среднее: %.2f%n", average);
    System.out.println("Максимум: " + max);
    System.out.println("Дней от 60 минут: " + count);
}
