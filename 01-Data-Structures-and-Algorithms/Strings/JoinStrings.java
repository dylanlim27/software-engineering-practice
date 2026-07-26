import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.OutputStream;
import java.util.ArrayList;

/**
 * Solution for the "Join Strings" problem.
 * 
 * When concatenating a large number of strings, using StringBuilder in a naive way 
 * can lead to O(N^2) time complexity due to repeated string copying.
 * 
 * Instead of physically concatenating strings during each operation, we build a 
 * Directed Tree where a directed edge from A to B means "String B is appended to String A".
 * After all operations, we perform a Depth First Search (DFS) starting from the root 
 * (the only string never appended to another string) to print the final concatenated string in O(N) time.
 * 
 * Time Complexity: O(N) where N is the total length of all strings combined.
 * Space Complexity: O(N) for the adjacency list and call stack.
 */
public class JoinStrings {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        int numStrings = io.getInt();
        String[] words = new String[numStrings];
        
        // Storing operations flattened: 2 integers per operation
        int[] operations = new int[(numStrings - 1) * 2];

        for (int i = 0; i < numStrings; i++) {
            words[i] = io.getWord();
        }

        for (int i = 0; i < (numStrings - 1) * 2; i++) {
            operations[i] = io.getInt() - 1; // Convert to 0-based indexing
        }

        String result = concatenate(words, operations, numStrings);
        io.println(result);
        io.close();
    }

    /**
     * Constructs the tree of string concatenations and returns the final string.
     */
    public static String concatenate(String[] words, int[] operations, int numStrings) {
        @SuppressWarnings("unchecked")
        ArrayList<Integer>[] next = new ArrayList[numStrings];
        for (int i = 0; i < numStrings; i++) {
            next[i] = new ArrayList<>();
        }
        
        // Track which strings are appended to another to find the root
        boolean[] isAppended = new boolean[numStrings];
        
        for (int i = 0; i < (numStrings - 1) * 2; i += 2) {
            int a = operations[i];
            int b = operations[i + 1];
            next[a].add(b);
            isAppended[b] = true;
        }
    
        // Find the root (the string that was never appended to another)
        int startNode = 0;
        for (int i = 0; i < numStrings; i++) {
            if (!isAppended[i]) {
                startNode = i;
                break;
            }
        }
        
        StringBuilder result = new StringBuilder();
        buildString(startNode, words, next, result);
        return result.toString();
    }
    
    /**
     * Recursively traverses the append tree to build the final string.
     */
    private static void buildString(int index, String[] words, ArrayList<Integer>[] next, StringBuilder result) {
        result.append(words[index]);
        for (int nextIndex : next[index]) {
            buildString(nextIndex, words, next, result);
        }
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
