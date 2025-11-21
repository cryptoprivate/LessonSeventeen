package Tasks.TaskSeven;

import java.util.Scanner;

import static Tasks.TaskSeven.CheckPrinter.printCheck;

public class TaskSeven {
    public static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите количество записей:");
        int n = Integer.parseInt(scanner.nextLine());
        String[] values = new String[n];
        for (int i=0; i<n; ++i)
            values[i] = scanner.nextLine();
        printCheck(values);
    }
}
