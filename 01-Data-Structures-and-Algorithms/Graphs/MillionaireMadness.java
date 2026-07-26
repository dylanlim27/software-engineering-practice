import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.OutputStream;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.Arrays;

/**
 * Solution for the "Millionaire Madness" problem.
 * 
 * Uses Dijkstra's Algorithm (or a variation of Minimum Spanning Tree path finding) 
 * to find a path from the top-left to bottom-right of a grid that minimizes the 
 * maximum single height increase (ladder length) required.
 * 
 * We modify Dijkstra's by using the `max(current_ladder, height_diff)` as the 
 * path cost instead of the sum of edge weights. This effectively finds the "minimax" path.
 * 
 * Time Complexity: O(M * N * log(M * N)) where M is rows and N is columns.
 * Space Complexity: O(M * N) for the distance array and Priority Queue.
 */
public class MillionaireMadness {
    private static final int[] dx = {-1, 0, 1, 0};
    private static final int[] dy = {0, 1, 0, -1};
    
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);
        
        int rows = io.getInt();
        int cols = io.getInt();
        
        long[][] heights = new long[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                heights[i][j] = io.getLong();
            }
        }
        
        long result = findShortestLadder(heights, rows, cols);
        
        io.println(result);
        io.close();
    }
    
    /**
     * Finds the minimum required ladder length using Dijkstra's algorithm.
     */
    private static long findShortestLadder(long[][] heights, int rows, int cols) {
        long[][] minLadderHeight = new long[rows][cols];

        for (int i = 0; i < rows; i++) {
            Arrays.fill(minLadderHeight[i], Long.MAX_VALUE);
        }
        
        minLadderHeight[0][0] = 0;
        
        PriorityQueue<Cell> pq = new PriorityQueue<>(Comparator.comparingLong(c -> c.ladderNeeded));
        pq.add(new Cell(0, 0, 0));
        
        while (!pq.isEmpty()) {
            Cell current = pq.poll();
            
            // Reached the destination
            if (current.row == rows - 1 && current.col == cols - 1) {
                return current.ladderNeeded;
            }
            
            // Skip outdated nodes in the Priority Queue
            if (current.ladderNeeded > minLadderHeight[current.row][current.col]) {
                continue;
            }
            
            // Explore 4-directional neighbors
            for (int i = 0; i < 4; i++) {
                int newRow = current.row + dx[i];
                int newCol = current.col + dy[i];
                
                if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) {
                    long heightDiff = heights[newRow][newCol] - heights[current.row][current.col];
                    long ladderNeeded = (heightDiff > 0) ? heightDiff : 0;
                    
                    // The cost to reach neighbor is the max of path so far and the local jump
                    long maxLadderNeeded = Math.max(current.ladderNeeded, ladderNeeded);
                    
                    if (maxLadderNeeded < minLadderHeight[newRow][newCol]) {
                        minLadderHeight[newRow][newCol] = maxLadderNeeded;
                        pq.add(new Cell(newRow, newCol, maxLadderNeeded));
                    }
                }
            }
        }
        
        return -1;
    }

    /**
     * Helper class representing a cell in the priority queue.
     */
    static class Cell {
        int row;
        int col;
        long ladderNeeded;
        
        Cell(int row, int col, long ladderNeeded) {
            this.row = row;
            this.col = col;
            this.ladderNeeded = ladderNeeded;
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
