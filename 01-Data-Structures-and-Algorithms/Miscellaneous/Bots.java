import java.util.Arrays;
import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.OutputStream;

/**
 * Solution for the "Bots" problem.
 * 
 * Demonstrates Strongly Connected Components (SCCs) using Kosaraju's Algorithm.
 * 
 * Problem context: Bots are communicating in a directed graph. We need to identify 
 * the minimum number of programs to install such that all bots are infected. 
 * A bot infected by a program will spread it to all bots it has a path to.
 * 
 * Solution:
 * 1. Find all Strongly Connected Components (SCCs) in the directed graph.
 * 2. Condense the graph into a Directed Acyclic Graph (DAG) of SCCs.
 * 3. Count the number of SCCs with an in-degree of 0 (root SCCs). 
 *    These root SCCs must be infected manually.
 * 4. Separate these root SCCs into "solobots" (SCC of size 1) and "botnets" (SCC of size > 1).
 * 
 * Time Complexity: O(V + E) where V is bots and E is signals (Kosaraju's algorithm).
 * Space Complexity: O(V + E) to store the graph and reverse graph.
 */
public class Bots {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);
        
        int botCount = io.getInt();
        int signalCount = io.getInt();
        
        int[][] signals = new int[signalCount][2];
        for (int i = 0; i < signalCount; i++) {
            signals[i][0] = io.getInt(); // sender bot
            signals[i][1] = io.getInt(); // receiver bot
        }
        
        int[] programDistribution = calculateMinimumProgramDistribution(botCount, signals);
        io.println(programDistribution[0] + " " + programDistribution[1]);
        io.close();
    }
    
    private static int[] calculateMinimumProgramDistribution(int botCount, int[][] signals) {
        int[] outgoingSignalCount = new int[botCount];
        int[] incomingSignalCount = new int[botCount];
        
        for (int[] signal : signals) {
            outgoingSignalCount[signal[0]]++;
            incomingSignalCount[signal[1]]++;
        }
        
        int[][] signalNetwork = new int[botCount][];
        int[][] reverseSignalNetwork = new int[botCount][];
        
        for (int i = 0; i < botCount; i++) {
            signalNetwork[i] = new int[outgoingSignalCount[i]];
            reverseSignalNetwork[i] = new int[incomingSignalCount[i]];
        }
        
        Arrays.fill(outgoingSignalCount, 0);
        Arrays.fill(incomingSignalCount, 0);
        
        for (int[] signal : signals) {
            int sender = signal[0];
            int receiver = signal[1];
            signalNetwork[sender][outgoingSignalCount[sender]++] = receiver;
            reverseSignalNetwork[receiver][incomingSignalCount[receiver]++] = sender;
        }
        
        // Pass 1: Find processing order for the reverse graph
        int[] processingOrder = new int[botCount];
        boolean[] processed = new boolean[botCount];
        int orderIndex = botCount - 1;
        
        for (int i = 0; i < botCount; i++) {
            if (!processed[i]) {
                orderIndex = processOutgoingSignals(signalNetwork, processed, processingOrder, orderIndex, i);
            }
        }
        
        // Pass 2: Identify Strongly Connected Components (SCCs)
        int[] botGroupId = new int[botCount];
        Arrays.fill(processed, false);
        int botGroupCount = 0;
        
        for (int i = 0; i < botCount; i++) {
            int bot = processingOrder[i];
            if (!processed[bot]) {
                identifyBotGroup(reverseSignalNetwork, processed, botGroupId, botGroupCount, bot);
                botGroupCount++;
            }
        }
        
        // Size of each SCC
        int[] botGroupSize = new int[botGroupCount];
        for (int i = 0; i < botCount; i++) {
            botGroupSize[botGroupId[i]]++;
        }
        
        // Find which SCCs have an in-degree of 0 (are root SCCs)
        boolean[] isRootBotGroup = new boolean[botGroupCount];
        Arrays.fill(isRootBotGroup, true);
        
        for (int[] signal : signals) {
            int senderGroup = botGroupId[signal[0]];
            int receiverGroup = botGroupId[signal[1]];
            if (senderGroup != receiverGroup) {
                isRootBotGroup[receiverGroup] = false;
            }
        }
        
        int minSolobots = 0;
        int minBotnets = 0;
        
        for (int i = 0; i < botGroupCount; i++) {
            if (isRootBotGroup[i]) {
                if (botGroupSize[i] == 1) {
                    minSolobots++;
                } else {
                    minBotnets++;
                }
            }
        }
        
        return new int[]{minSolobots, minBotnets};
    }
    
    private static int processOutgoingSignals(int[][] signalNetwork, boolean[] processed, int[] processingOrder, int orderIndex, int bot) {
        processed[bot] = true;
        
        for (int targetBot : signalNetwork[bot]) {
            if (!processed[targetBot]) {
                orderIndex = processOutgoingSignals(signalNetwork, processed, processingOrder, orderIndex, targetBot);
            }
        }
        
        processingOrder[orderIndex--] = bot;
        return orderIndex;
    }
    
    private static void identifyBotGroup(int[][] reverseSignalNetwork, boolean[] processed, int[] botGroupId, int groupId, int bot) {
        processed[bot] = true;
        botGroupId[bot] = groupId;
        
        for (int sourceBot : reverseSignalNetwork[bot]) {
            if (!processed[sourceBot]) {
                identifyBotGroup(reverseSignalNetwork, processed, botGroupId, groupId, sourceBot);
            }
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
