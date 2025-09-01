import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class PolynomialFromRoots {

    // Convert "value" string to decimal given its base
    private static long decodeRoot(String value, int base) {
        return Long.parseLong(value, base); // supports base 2..36
    }

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Usage: java PolynomialFromRoots <input.json>");
            return;
        }

        // Step 1: Read JSON file
        String content = new String(Files.readAllBytes(Paths.get(args[0])));
        JSONObject obj = new JSONObject(content);

        // Step 2: Extract n, k
        JSONObject keysObj = obj.getJSONObject("keys");
        int n = keysObj.getInt("n");
        int k = keysObj.getInt("k");

        // Step 3: Decode first k roots
        List<Long> roots = new ArrayList<>();
        for (int i = 1; i <= k; i++) {
            JSONObject rootObj = obj.getJSONObject(String.valueOf(i));
            int base = Integer.parseInt(rootObj.getString("base"));
            String value = rootObj.getString("value");
            roots.add(decodeRoot(value, base));
        }

        // Step 4: Build polynomial coefficients
        List<Long> coeffs = new ArrayList<>();
        coeffs.add(1L);

        for (long r : roots) {
            List<Long> newCoeffs = new ArrayList<>(Collections.nCopies(coeffs.size() + 1, 0L));
            for (int i = 0; i < coeffs.size(); i++) {
                newCoeffs.set(i, newCoeffs.get(i) + coeffs.get(i));             // multiply by x
                newCoeffs.set(i + 1, newCoeffs.get(i + 1) - r * coeffs.get(i)); // multiply by -r
            }
            coeffs = newCoeffs;
        }

        // Step 5: Print result
        System.out.println("Polynomial coefficients:");
        for (long c : coeffs) {
            System.out.print(c + " ");
        }
        System.out.println();

        System.out.println("Decoded roots:");
        for (long r : roots) {
            System.out.print(r + " ");
        }
        System.out.println();
    }
}
