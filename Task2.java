import java.util.HashSet;
import java.util.Set;

public class Task2 {
    public static void main(String[] args) {
        String str = "Hello";
        Set<Character> st = new HashSet<>();

       for (int i = 0; i < str.length(); i++) {
            if (!st.add(str.charAt(i))) {
                System.out.println(str.charAt(i));
            }
        }
    }
}
