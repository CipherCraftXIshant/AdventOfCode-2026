
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<Integer, Integer> freq = new HashMap<>();

        while (sc.hasNextInt()) {
            int num = sc.nextInt();
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        List<Map.Entry<Integer, Integer>> entries =
                new ArrayList<>(freq.entrySet());

        // Sort by frequency in ascending order
        entries.sort((a, b) ->
                Integer.compare(a.getValue(), b.getValue()));

        long ans = 1;

        System.out.println("Three least frequent IDs:");

        for (int i = 0; i < 3; i++) {
            int id = entries.get(i).getKey();
            int count = entries.get(i).getValue();

            System.out.println(id + " -> " + count + " times");
            ans *= id;
        }

        System.out.println("Final Answer: " + ans);
    }
}
