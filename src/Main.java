import Tasks.TaskOne.*;
import Tasks.TaskTwo.*;
import Tasks.TaskThree.*;
import Tasks.TaskFour.*;
import Tasks.TaskFive.*;
import Tasks.TaskSix.*;
import Tasks.TaskSeven.*;

public class Main {
    public static void main(String[] args) {
        TaskOne();
        TaskTwo();
        TaskThree();
        TaskFour();
        TaskFive();
        TaskSix();
        TaskSeven();
    }

    public static void TaskOne() {
        TaskOne.main();
    }

    public static void TaskTwo() {
        TaskTwo.main();
    }

    public static void TaskThree() {
        TaskThree.main();
    }

    public static void TaskFour() {
        TaskFour.main();
    }

    public static void TaskFive() {
        TaskFive.gradeBeautifier("вероника,чехова,ФИЗИКА,5;анна,строкова,МАТЕМАТИКА,4;иван,петров,ГЕОМЕТРИЯ,5");
    }

    public static void TaskSix() {
        String[] input = {
                "Вероника Чехова физика — Безупречно",
                "Анна Строкова математика — Потрясающе",
                "Иван Петров геометрия — Безупречно"
        };
        System.out.println(TaskSix.main(input));
    }

    public static void TaskSeven() {
        TaskSeven.main();
    }
}