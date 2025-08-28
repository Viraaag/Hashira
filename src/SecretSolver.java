import org.json.JSONObject;
import org.json.JSONTokener;
import java.io.FileReader;
import java.util.*;

public class SecretSolver {
    public static void main(String[] args) {
        try {
            // Path to JSON file (relative to project root)
            String filePath = "resources/input.json";
            JSONObject obj = new JSONObject(new JSONTokener(new FileReader(filePath)));

            // Extract n, k
            JSONObject keys = obj.getJSONObject("keys");
            int n = keys.getInt("n");
            int k = keys.getInt("k");

            // Extract points
            List<Integer> xs = new ArrayList<>();
            List<Long> ys = new ArrayList<>();

            for (String key : obj.keySet()) {
                if (key.equals("keys")) continue;

                int x = Integer.parseInt(key);
                JSONObject pair = obj.getJSONObject(key);
                int base = Integer.parseInt(pair.getString("base"));
                String valStr = pair.getString("value");

                long y = Long.parseLong(valStr, base);

                xs.add(x);
                ys.add(y);
            }

            // Use first k points
            int[] x = new int[k];
            long[] y = new long[k];
            for (int i = 0; i < k; i++) {
                x[i] = xs.get(i);
                y[i] = ys.get(i);
            }

            // Lagrange interpolation at x=0 → secret
            double secret = 0;
            for (int i = 0; i < k; i++) {
                double term = y[i];
                for (int j = 0; j < k; j++) {
                    if (i != j) {
                        term *= (0 - x[j]) / (double)(x[i] - x[j]);
                    }
                }
                secret += term;
            }

            System.out.println("Secret (c) = " + Math.round(secret));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
