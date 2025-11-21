package Tasks.TaskFour;

public class TaskFour {

    public static boolean isPalindromeWord(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.reverse();
        return sb.toString().equals(str);
    }

    public static void main(){
        System.out.println(isPalindromeWord("казак"));
    }
}
