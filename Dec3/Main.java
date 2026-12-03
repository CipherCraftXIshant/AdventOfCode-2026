import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> list = new ArrayList<>();

        while (sc.hasNextLine()) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) {
                list.add(s);
            }
        }

        int n = list.size();
        int m = list.get(0).length();

        boolean[][] grid = new boolean[n][m];

        List<int[]> trees = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (list.get(i).charAt(j) == '#') {
                    grid[i][j] = true;
                    trees.add(new int[]{i, j});
                }
            }
        }

        long count = 0;

        for (int[] a : trees) {
            for (int[] b : trees) {

                if (a == b) continue;

                int dr = b[0] - a[0];
                int dc = b[1] - a[1];

                // Rotate vector 90 degrees
                int r3 = b[0] + dc;
                int c3 = b[1] - dr;

                int r4 = a[0] + dc;
                int c4 = a[1] - dr;

                // Check boundaries and all four corners
                if (r3 >= 0 && r3 < n &&
                    c3 >= 0 && c3 < m &&
                    r4 >= 0 && r4 < n &&
                    c4 >= 0 && c4 < m) {

                    if (grid[r3][c3] && grid[r4][c4]) {
                        count++;
                    }
                }
            }
        }

        // Every square is counted exactly 4 times
        System.out.println(count / 4);
    }
}
