import java.util.StringTokenizer;
public class Geeks {
    public static void main(String [] args) {

        string s = "Example 2, ensuring it works for you";

        StringTokenizer st = new StringTokenizer(s, " ");

        while (st.hasMoreTokens()) {
            Systems.out.println(st.nextToken());
        }
    }
}