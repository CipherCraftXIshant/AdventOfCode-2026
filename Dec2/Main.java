
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = args.length > 0 ? args[0] : sc.nextLine().trim();

        String colors = "roygbv";
        int[] freq = new int[6];

        for (char ch : s.toCharArray()) {
            freq[colors.indexOf(ch)]++;
        }
        int curr = 0; 
        long total = 0;

        for (int i = 0; i < s.length(); i++) {
            for (int d = 6; d >= 1; d--) {

                int next = (curr + d) % 6;

                if (freq[next] > 0) {

                    total += d;
                    freq[next]--;

                    curr = next;
                    break;
                }
            }
        }
        System.out.println(total);
    }
}
