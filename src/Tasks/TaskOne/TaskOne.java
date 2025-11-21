package Tasks.TaskOne;

public class TaskOne {
    public static void main() {

        String start = "Привет! Меня зовут ";

        StringBuilder hello = new StringBuilder(); // создайте StringBuilder с началом start
        hello.append("Андрей"); // добавьте подстроку "<ваше имя>"
        hello.append(". Я из города "); // добавьте подстроку ". Я из города "
        hello.append("Зеленодольск."); // добавьте подстроку "<ваш город>."



        String asString = start + hello.toString();
        System.out.println(asString);
    }
}