import org.json.JSONObject;
import org.json.JSONTokener;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class Main {

    
    private static BigInteger decodeValue(String value, int base) {
        return new BigInteger(value, base);
    }
    private static BigInteger lagrangeInterpolation(List<Integer> xs, List<BigInteger> ys, int k) {
        BigInteger result = BigInteger.ZERO;

        for (int i = 0; i < k; i++) {
            BigInteger term = ys.get(i);

            for (int j = 0; j < k; j++) {
                if (i != j) {
              
                    term = term.multiply(BigInteger.valueOf(-xs.get(j)));
                    term = term.divide(BigInteger.valueOf(xs.get(i) - xs.get(j)));
                }
            }
            result = result.add(term);
        }

        return result;
    }

    public static void main(String[] args) {
        try {
        
            String fileName = args.length > 0 ? args[0] : "testcase.json";

            InputStream is = new FileInputStream(fileName);
            JSONObject json = new JSONObject(new JSONTokener(is));

      
            JSONObject keys = json.getJSONObject("keys");
            int n = keys.getInt("n");
            int k = keys.getInt("k");
            System.out.println("n = " + n + ", k = " + k);

          
            List<Integer> xs = new ArrayList<>();
            List<BigInteger> ys = new ArrayList<>();

        
            for (int i = 1; i <= n; i++) {
                String idx = String.valueOf(i);
                if (json.has(idx)) {
                    JSONObject root = json.getJSONObject(idx);
                    int base = Integer.parseInt(root.getString("base"));
                    String value = root.getString("value");

                    BigInteger y = decodeValue(value, base);
                    int x = i; 

                    xs.add(x);
                    ys.add(y);

                    System.out.println("x = " + x + ", base = " + base + ", encoded = " + value + ", decoded y = " + y);
                }
            }
            BigInteger constant = lagrangeInterpolation(xs, ys, k);

            System.out.println("\nRecovered constant term (P(0)) = " + constant);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
