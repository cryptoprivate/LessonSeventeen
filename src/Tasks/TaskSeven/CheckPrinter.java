package Tasks.TaskSeven;

public class CheckPrinter {
    public static void printCheck(String[] items) {
        for (String item : items) {
            String[] parts = item.split(", ");
            String name = parts[0];
            String quantity = parts[1];
            String price = parts[2];

            System.out.printf("%-10s%-7s%s%n", name, quantity, price);
        }
    }
}
