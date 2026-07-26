import java.util.StringTokenizer;
import java.io.BufferedReader;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.OutputStream;

/**
 * Solution for the "Nicknames" problem.
 * 
 * Uses an AVL Tree to efficiently query the number of strings that start with a given prefix.
 * Time Complexity:
 * - Insert: O(log N)
 * - Prefix Search (lower_bound, findMinP, getRank): O(log N)
 * Space Complexity: O(N) where N is the number of nicknames inserted.
 */
public class Nicknames {
    public static void main(String[] args) {
        Kattio io = new Kattio(System.in, System.out);
        int numNicknames = io.getInt();
        AVLTree tree = new AVLTree();

        for (int i = 0; i < numNicknames; i++) {
            tree.insert(io.getWord());
        }

        int numQueries = io.getInt();
        for (int i = 0; i < numQueries; i++) {
            String prefix = io.getWord();
            Node lowerBoundNode = tree.lowerBound(prefix);

            if (lowerBoundNode == null || !lowerBoundNode.key.startsWith(prefix)) {
                io.println(0);
            } else {
                int startRank = tree.getRank(lowerBoundNode);
                if (startRank == -1) {
                    io.println(0);
                    continue;
                }

                Node upperBoundNode = tree.findPrefixUpperBound(prefix);
                if (upperBoundNode == null) {
                    io.println(tree.getTotalNodes() - startRank);
                } else {
                    int endRank = tree.getRank(upperBoundNode);
                    if (endRank == -1) {
                        io.println(0);
                        continue;
                    }
                    io.println(endRank - startRank);
                }
            }
        }
        io.close();
    }

    /**
     * AVL Tree implementation supporting order statistics and prefix bounding.
     */
    static class AVLTree {
        private Node root;

        private int height(Node n) {
            return (n == null) ? 0 : n.height;
        }

        private int size(Node n) {
            return (n == null) ? 0 : n.size;
        }

        private void update(Node n) {
            if (n != null) {
                n.height = Math.max(height(n.left), height(n.right)) + 1;
                n.size = 1 + size(n.left) + size(n.right);
            }
        }

        private Node rightRotate(Node y) {
            Node x = y.left;
            Node t2 = x.right;
            x.right = y;
            y.left = t2;
            update(y);
            update(x);
            return x;
        }

        private Node leftRotate(Node x) {
            Node y = x.right;
            Node t2 = y.left;
            y.left = x;
            x.right = t2;
            update(x);
            update(y);
            return y;
        }

        private int getBalance(Node n) {
            return (n == null) ? 0 : height(n.left) - height(n.right);
        }

        public void insert(String key) {
            root = insert(root, key);
        }

        private Node insert(Node node, String key) {
            if (node == null) return new Node(key);
            
            int cmp = key.compareTo(node.key);
            if (cmp < 0) node.left = insert(node.left, key);
            else if (cmp > 0) node.right = insert(node.right, key);
            else return node; // Duplicate keys are ignored in this set
            
            update(node);
            int balance = getBalance(node);
            
            // Left Left Case
            if (balance > 1 && key.compareTo(node.left.key) < 0) return rightRotate(node);
            // Right Right Case
            if (balance < -1 && key.compareTo(node.right.key) > 0) return leftRotate(node);
            // Left Right Case
            if (balance > 1 && key.compareTo(node.left.key) > 0) {
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
            // Right Left Case
            if (balance < -1 && key.compareTo(node.right.key) < 0) {
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }
            return node;
        }

        public Node lowerBound(String key) {
            Node result = null;
            Node current = root;
            while (current != null) {
                if (current.key.compareTo(key) >= 0) {
                    result = current;
                    current = current.left;
                } else {
                    current = current.right;
                }
            }
            return result;
        }

        /**
         * Finds the first node strictly greater than the given prefix that does not start with the prefix.
         */
        public Node findPrefixUpperBound(String prefix) {
            Node result = null;
            Node current = root;
            while (current != null) {
                boolean startsWithPrefix = current.key.startsWith(prefix);
                int cmp = current.key.compareTo(prefix);
                if (cmp >= 0 && !startsWithPrefix) {
                    result = current;
                    current = current.left;
                } else {
                    current = current.right;
                }
            }
            return result;
        }

        /**
         * Returns the 0-based rank of the given target node.
         * The rank is the number of elements strictly smaller than the target node's key.
         */
        public int getRank(Node targetNode) {
            if (targetNode == null) return -1;
            String key = targetNode.key;
            int rank = 0;
            Node current = root;
            while (current != null) {
                int cmp = key.compareTo(current.key);
                if (cmp < 0) {
                    current = current.left;
                } else if (cmp > 0) {
                    rank += 1 + size(current.left);
                    current = current.right;
                } else {
                    rank += size(current.left);
                    return rank;
                }
            }
            return -1;
        }

        public int getTotalNodes() {
            return size(root);
        }
    }

    /**
     * Node structure for the AVL Tree.
     */
    static class Node {
        String key;
        int height;
        int size;
        Node left, right;

        public Node(String key) {
            this.key = key;
            this.height = 1;
            this.size = 1;
            this.left = null;
            this.right = null;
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
