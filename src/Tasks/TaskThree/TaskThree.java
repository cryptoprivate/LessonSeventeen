package Tasks.TaskThree;

public class TaskThree {
    static int numberOfRepeats(String text, String substring) {
        StringBuilder sb = new StringBuilder(text);
        int count = 0;

        while (true) {
            int index = sb.indexOf(substring);
            if (index == -1) {
                break;
            }
            count++;
            sb.delete(0, index + substring.length());
        }
        return count;
    }

    public static void main(){
        System.out.println(numberOfRepeats("helloooooooo","o"));
    }
}
