import java.util.*;
import java.io.*;

/**
 * Solution for the "Card Trading" problem.
 * 
 * Demonstrates a Greedy Algorithm. We need to acquire exactly K combos of cards,
 * and we want to maximize our profit (or minimize our losses).
 * For each card type, we either:
 *  1. Buy the remaining cards needed to make a combo.
 *  2. Sell the cards we already have of this type.
 * 
 * The opportunity cost of buying a combo instead of selling our current cards is 
 * `buyComboPrice + sellProfit`. By sorting the card types based on this opportunity cost 
 * in ascending order, we greedily pick the cheapest K cards to form a combo, and 
 * sell the rest.
 * 
 * Time Complexity: O(T log T) where T is the number of card types (due to sorting).
 * Space Complexity: O(T) to store card costs and prices.
 */
public class CardTrading {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);

        int numCards = io.getInt();
        int numTypes = io.getInt();
        int requiredCombos = io.getInt();

        int[] cardCounts = new int[numTypes + 1];
        for (int i = 0; i < numCards; i++) {
            int type = io.getInt();
            cardCounts[type]++;
        }

        int[] buyPrices = new int[numTypes + 1];
        int[] sellPrices = new int[numTypes + 1];
        for (int i = 1; i <= numTypes; i++) {
            buyPrices[i] = io.getInt();
            sellPrices[i] = io.getInt();
        }

        List<CardType> cardTypes = new ArrayList<>();
        for (int i = 1; i <= numTypes; i++) {
            int count = cardCounts[i];
            // Buy what is needed to reach a combo of 2 cards
            long buyComboCost = (long) Math.max(0, 2 - count) * buyPrices[i];
            long sellProfit = (long) count * sellPrices[i];
            cardTypes.add(new CardType(i, buyComboCost, sellProfit));
        }

        // Sort greedily by lowest opportunity cost (cost to buy combo + profit lost from not selling)
        Collections.sort(cardTypes, new Comparator<CardType>() {
            @Override
            public int compare(CardType c1, CardType c2) {
                long oppCost1 = c1.buyComboCost + c1.sellProfit;
                long oppCost2 = c2.buyComboCost + c2.sellProfit;
                
                if (oppCost1 != oppCost2) {
                    return Long.compare(oppCost1, oppCost2);
                }
                // Tie-breaker: lowest buy cost
                return Long.compare(c1.buyComboCost, c2.buyComboCost);
            }
        });

        long totalProfit = 0;
        // Initially assume we sell everything
        for (CardType c : cardTypes) {
            totalProfit += c.sellProfit;
        }

        // For the first K types, we buy instead of sell, 
        // so we subtract the opportunity cost from total profit
        for (int i = 0; i < requiredCombos; i++) {
            CardType c = cardTypes.get(i);
            totalProfit -= (c.buyComboCost + c.sellProfit);
        }

        io.println(totalProfit);
        io.close();
    }

    /**
     * Helper class representing the trade-offs for each card type.
     */
    static class CardType {
        int cardID;
        long buyComboCost;
        long sellProfit;

        public CardType(int cardID, long buyComboCost, long sellProfit) {
            this.cardID = cardID;
            this.buyComboCost = buyComboCost;
            this.sellProfit = sellProfit;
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
