package Tasks.TaskSix;

import java.util.ArrayList;
import java.util.List;

import static Tasks.TaskSix.GradesReversed.gradeStringToInt;

public class TaskSix {
    public static String main(String[] grades){
        List<String> parts = new ArrayList<>();
        for (String line : grades) {
            String[] tokens = line.split(" ");
            String name = tokens[0].toLowerCase();
            String surname = tokens[1].toLowerCase();
            String subject = tokens[2].toLowerCase();
            String gradeNum = gradeStringToInt(tokens[4]);

            String record = String.join(",", name, surname, subject, gradeNum);
            parts.add(record);
        }
        return String.join(";", parts);
    }
}
