import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.OutputStream;

/**
 * Solution for the "Almost Union-Find" problem.
 * 
 * Demonstrates a modified Disjoint Set Union (DSU) data structure.
 * Standard DSU supports Union and Find operations. This problem requires
 * a "Move" operation, which moves a specific element from its current set to another.
 * 
 * To support "Move" without affecting other elements in the same set (which might 
 * be pointing to the moved element in the DSU tree), we use a mapping array (`setId`).
 * The `setId` array maps a logical element to its actual node in the DSU tree.
 * 
 * Time Complexity:
 * - Union: O(α(N))
 * - Move: O(α(N))
 * - Query (Sum and Count): O(α(N))
 * Space Complexity: O(N)
 */
public class AlmostUnionFind {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        while (io.hasMoreTokens()) {
            int n = io.getInt();
            int m = io.getInt();

            // setId[i] maps logical element i to its physical node in the DSU
            int[] setId = new int[n + 1];
            int[] parent = new int[n + 1];
            long[] sum = new long[n + 1];
            int[] count = new int[n + 1];

            // Initialize DSU
            for (int i = 1; i <= n; i++) {
                setId[i] = i;
                parent[i] = i;
                sum[i] = i;
                count[i] = 1;
            }

            for (int op = 0; op < m; op++) {
                int type = io.getInt();
                
                if (type == 1) { // Union
                    int p = io.getInt();
                    int q = io.getInt();

                    int rootP = find(setId[p], parent);
                    int rootQ = find(setId[q], parent);

                    if (rootP != rootQ) {
                        parent[rootQ] = rootP;
                        sum[rootP] += sum[rootQ];
                        count[rootP] += count[rootQ];
                    }
                } else if (type == 2) { // Move p to the set containing q
                    int p = io.getInt();
                    int q = io.getInt();

                    int rootP = find(setId[p], parent);
                    int rootQ = find(setId[q], parent);

                    if (rootP == rootQ) {
                        continue;
                    }

                    // Remove p from its current set
                    sum[rootP] -= p;
                    count[rootP]--;

                    // Add p to q's set
                    sum[rootQ] += p;
                    count[rootQ]++;

                    // Update the mapping so logical element p now points directly to rootQ
                    setId[p] = rootQ;
                } else if (type == 3) { // Query sum and count of the set containing p
                    int p = io.getInt();
                    int root = find(setId[p], parent);
                    io.println(count[root] + " " + sum[root]);
                }
            }
        }

        io.close();
    }

    /**
     * Path compression find.
     * Amortized O(α(N)) time complexity where α is the inverse Ackermann function.
     */
    private static int find(int x, int[] parent) {
        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }
        return parent[x];
    }
}

/**
 * Fast I/O class for Competitive Programming
 */
class Kattio extends PrintWriter {
    public Kattio(InputStream i) {
        super(new BufferedOutputStream(System.out));
        r = new BufferedReader(new InputStreamReader(i));
    }
    public Kattio(InputStream i, OutputStream o) {
        super(new BufferedOutputStream(o));
        r = new BufferedReader(new InputStreamReader(i));
    }

    public boolean hasMoreTokens() {
        return peekToken() != null;
    }

    public int getInt() {
        return Integer.parseInt(nextToken());
    }

    public double getDouble() {
        return Double.parseDouble(nextToken());
    }

    public long getLong() {
        return Long.parseLong(nextToken());
    }

    public String getWord() {
        return nextToken();
    }

    private BufferedReader r;
    private String line;
    private StringTokenizer st;
    private String token;

    private String peekToken() {
        if (token == null)
            try {
                while (st == null || !st.hasMoreTokens()) {
                    line = r.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                }
                token = st.nextToken();
            } catch (IOException e) { }
        return token;
    }

    private String nextToken() {
        String ans = peekToken();
        token = null;
        return ans;
    }
}
