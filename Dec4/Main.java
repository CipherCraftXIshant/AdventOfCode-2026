import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        // Remove newlines by concatenating all lines
        while (sc.hasNextLine()) {
            sb.append(sc.nextLine().trim());
        }

        String s = sb.toString();
        int n = s.length();

        for (int p = 1; p <= n; p++) {
            char[] pattern = new char[p];
            boolean valid = true;

            for (int i = 0; i < n; i++) {
                char ch = s.charAt(i);

                if (ch == '?') continue;

                int idx = i % p;

                if (pattern[idx] == '\0') {
                    pattern[idx] = ch;
                } else if (pattern[idx] != ch) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                System.out.println(p);
                return;
            }
        }
    }
}