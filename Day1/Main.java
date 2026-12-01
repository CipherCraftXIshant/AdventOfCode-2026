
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

        entries.sort((a, b) ->
                b.getValue().compareTo(a.getValue()));

        long ans = 1;

        System.out.println("Top 3 IDs:");

        for (int i = 0; i < 3; i++) {
            int id = entries.get(i).getKey();
            int count = entries.get(i).getValue();

            System.out.println(id + " -> " + count + " times");
            ans *= id;
        }

        System.out.println("Final Answer: " + ans);
    }
}
