import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.OutputStream;

/**
 * Solution for the "Best Relay Team" problem.
 * 
 * Demonstrates a Greedy Algorithm. We need to select 4 runners to minimize the total relay time.
 * One runner runs the first leg (flying start), and the other three run the remaining legs.
 * 
 * Naive Approach: For each runner as the 1st leg, sort the remaining runners by their other-leg time. 
 * This takes O(N^2 log N) which is slow.
 * 
 * Optimized Approach: 
 * We only need to sort all runners by their other-leg time ONCE. 
 * Then, for each runner acting as the 1st leg, we just pick the top 3 fastest remaining runners 
 * from our pre-sorted list.
 * 
 * Time Complexity: O(N log N) for the initial sort + O(N) to check all 1st leg candidates.
 * Space Complexity: O(N) to store runner details.
 */
public class BestRelayTeam {
    public static void main (String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        int n = io.getInt(); 
        Runner[] runners = new Runner[n];

        for (int i = 0; i < n; i++) {
            runners[i] = new Runner(io.getWord(), io.getDouble(), io.getDouble());
        }

        // Pre-sort runners by their "other legs" timing to optimize greedy selection
        Runner[] sortedByOtherLegs = Arrays.copyOf(runners, n);
        Arrays.sort(sortedByOtherLegs, Comparator.comparingDouble(r -> r.otherLegTiming));

        double bestTotalTime = Double.MAX_VALUE;
        String[] bestTeam = new String[4];

        // Try each runner as the first leg
        for (int i = 0; i < n; i++) {
            Runner firstLegRunner = runners[i];
            double currentTeamTime = firstLegRunner.firstLegTiming;
            String[] currentTeam = new String[4];
            currentTeam[0] = firstLegRunner.name;

            int runnersPicked = 1;
            for (int j = 0; j < n && runnersPicked < 4; j++) {
                // Ensure we don't pick the same runner again
                if (!sortedByOtherLegs[j].name.equals(firstLegRunner.name)) {
                    currentTeamTime += sortedByOtherLegs[j].otherLegTiming;
                    currentTeam[runnersPicked] = sortedByOtherLegs[j].name;
                    runnersPicked++;
                }
            }

            if (currentTeamTime < bestTotalTime) {
                bestTotalTime = currentTeamTime;
                bestTeam = currentTeam;
            }
        }

        io.println(String.format("%.9f", bestTotalTime));
        for (String runnerName : bestTeam) {
            io.println(runnerName);
        }

        io.close();
    }

    /**
     * Helper class representing a relay runner.
     */
    static class Runner {
        String name;
        double firstLegTiming;
        double otherLegTiming;

        public Runner(String name, double firstLegTiming, double otherLegTiming) {
            this.name = name;
            this.firstLegTiming = firstLegTiming;
            this.otherLegTiming = otherLegTiming;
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
