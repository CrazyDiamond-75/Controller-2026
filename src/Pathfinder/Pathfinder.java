
import java.util.*;

public class Pathfinder {

    // Normal valid nodes (forward direction)
    private static final int KH_ST_0_F = 0;
    private static final int KH_ST_1_F = 1;
    private static final int KH_ST_2_F = 2;
    private static final int KH_ST_3_F = 3;
    private static final int KH_ST_4_F = 4;
    private static final int KH_ST_5_F = 5;
    private static final int KH_ST_6_F = 6;
    private static final int KH_LN_0_F = 7;
    private static final int KH_LN_1_F = 8;
    private static final int KH_LN_2_F = 9;
    private static final int KH_LN_3_F = 10;
    private static final int KH_LN_4_F = 11;
    private static final int KH_LN_5_F = 12;
    private static final int KH_LN_6_F = 13;
    private static final int KH_LN_7_F = 14;
    private static final int KH_LN_8_F = 15;
    private static final int KIO_LN_0_F = 16;
    private static final int KIO_LN_1_F = 17;
    private static final int OC_ST_0 = 18;
    private static final int OC_ST_1 = 19;
    private static final int OC_ST_2 = 20;
    private static final int OC_ST_3 = 21;
    private static final int OC_ST_4 = 22;
    private static final int OC_LN_0 = 23;
    private static final int OC_LN_1 = 24;
    private static final int OC_LN_2 = 25;
    private static final int OC_LN_3 = 26;
    private static final int OC_LN_4 = 27;
    private static final int OC_LN_5 = 28;
    private static final int OC_JCT_0 = 29;
    private static final int IC_JCT_0 = 30;
    private static final int IC_LN_0 = 31;
    private static final int IC_LN_1 = 32;
    private static final int IC_LN_2 = 33;
    private static final int IC_LN_3 = 34;
    private static final int IC_LN_4 = 35;
    private static final int IC_LN_5 = 36;
    private static final int IC_ST_0 = 37;
    private static final int IC_ST_1 = 38;
    private static final int IC_ST_2 = 39;
    private static final int IC_ST_3 = 40;
    private static final int IC_ST_4 = 41;
    private static final int IO_LN_0 = 42;
    private static final int IO_LN_1 = 43;
    private static final int IO_LN_2 = 44;
    private static final int OI_LN_0 = 45;
    private static final int OI_LN_1 = 46;
    private static final int OI_LN_2 = 47;

    // Extra nodes to fix BFS problems
    private static final int KH_ST_0_B = 48;
    private static final int KH_ST_1_B = 49;
    private static final int KH_ST_2_B = 50;
    private static final int KH_ST_3_B = 51;
    private static final int KH_ST_4_B = 52;
    private static final int KH_ST_5_B = 53;
    private static final int KH_ST_6_B = 54;
    private static final int KH_LN_0_B = 55;
    private static final int KH_LN_1_B = 56;
    private static final int KH_LN_2_B = 57;
    private static final int KH_LN_3_B = 58;
    private static final int KH_LN_4_B = 59;
    private static final int KH_LN_5_B = 60;
    private static final int KH_LN_6_B = 61;
    private static final int KH_LN_7_B = 62;
    private static final int KH_LN_8_B = 63;
    private static final int KIO_LN_0_B = 64;
    private static final int KIO_LN_1_B = 65;
    private static final int OC_ST_0_F = 66;
    private static final int OC_ST_0_B = 67;
    private static final int OC_ST_4_F = 68;
    private static final int OC_ST_4_B = 69;

    private static final String[] toStr = new String[] {
            "KH_ST_0",
            "KH_ST_1",
            "KH_ST_2",
            "KH_ST_3",
            "KH_ST_4",
            "KH_ST_5",
            "KH_ST_6",
            "KH_LN_0",
            "KH_LN_1",
            "KH_LN_2",
            "KH_LN_3",
            "KH_LN_4",
            "KH_LN_5",
            "KH_LN_6",
            "KH_LN_7",
            "KH_LN_8",
            "KIO_LN_0",
            "KIO_LN_1",
            "OC_ST_0",
            "OC_ST_1",
            "OC_ST_2",
            "OC_ST_3",
            "OC_ST_4",
            "OC_LN_0",
            "OC_LN_1",
            "OC_LN_2",
            "OC_LN_3",
            "OC_LN_4",
            "OC_LN_5",
            "OC_JCT_0",
            "IC_JCT_0",
            "IC_LN_0",
            "IC_LN_1",
            "IC_LN_2",
            "IC_LN_3",
            "IC_LN_4",
            "IC_LN_5",
            "IC_ST_0",
            "IC_ST_1",
            "IC_ST_2",
            "IC_ST_3",
            "IC_ST_4",
            "IO_LN_0",
            "IO_LN_1",
            "IO_LN_2",
            "OI_LN_0",
            "OI_LN_1",
            "OI_LN_2",
            "KH_ST_0",
            "KH_ST_1",
            "KH_ST_2",
            "KH_ST_3",
            "KH_ST_4",
            "KH_ST_5",
            "KH_ST_6",
            "KH_LN_0",
            "KH_LN_1",
            "KH_LN_2",
            "KH_LN_3",
            "KH_LN_4",
            "KH_LN_5",
            "KH_LN_6",
            "KH_LN_7",
            "KH_LN_8",
            "KIO_LN_0",
            "KIO_LN_1",
            "OC_ST_0",
            "OC_ST_0",
            "OC_ST_4",
            "OC_ST_4",
    };
    private static final int[][] succ = new int[][] {
            new int[] { KIO_LN_0_F, KH_ST_1_F, KH_ST_2_F, KH_ST_3_F, KH_ST_4_F, KH_ST_5_F },
            new int[] { KH_ST_6_F },
            new int[] { KH_ST_6_F },
            new int[] { KH_ST_6_F },
            new int[] { KH_ST_6_F },
            new int[] { KH_ST_6_F },
            new int[] { KH_LN_0_F, KIO_LN_1_F },
            new int[] { KH_LN_1_F },
            new int[] { KH_LN_2_F },
            new int[] { KH_LN_3_F, KH_LN_4_F },
            new int[] { KH_LN_5_F },
            new int[] { KH_LN_6_F },
            new int[] { KH_LN_7_F },
            new int[] { KH_LN_7_F },
            new int[] { KH_LN_8_F },
            new int[] { KH_ST_0_F },
            new int[] { KH_ST_0_F },
            new int[] { OC_ST_0_F },
            new int[] {},
            new int[] { OC_ST_4_F },
            new int[] { OC_ST_4_F },
            new int[] { OC_ST_4_F },
            new int[] {},
            new int[] { OC_JCT_0 },
            new int[] { OC_LN_2 },
            new int[] { OC_LN_3 },
            new int[] { OC_LN_4 },
            new int[] { OC_LN_5 },
            new int[] { OC_ST_0_F },
            new int[] { OI_LN_0, OC_LN_1 },
            new int[] { IC_LN_5, IO_LN_0 },
            new int[] { IC_LN_1 },
            new int[] { IC_LN_2 },
            new int[] { IC_LN_3 },
            new int[] { IC_LN_4 },
            new int[] { IC_JCT_0 },
            new int[] { IC_ST_0 },
            new int[] { IC_ST_1, IC_ST_2, IC_ST_3 },
            new int[] { IC_ST_4 },
            new int[] { IC_ST_4 },
            new int[] { IC_ST_4 },
            new int[] { IC_LN_0, OC_ST_0_B },
            new int[] { IO_LN_1 },
            new int[] { IO_LN_2 },
            new int[] { OC_JCT_0 },
            new int[] { OI_LN_1 },
            new int[] { OI_LN_2 },
            new int[] { IC_JCT_0 },
            new int[] { KH_LN_8_B, KIO_LN_0_B },
            new int[] { KH_ST_0_B },
            new int[] { KH_ST_0_B },
            new int[] { KH_ST_0_B },
            new int[] { KH_ST_0_B },
            new int[] { KH_ST_0_B },
            new int[] { KH_ST_1_B, KH_ST_2_B, KH_ST_3_B, KH_ST_4_B, KH_ST_5_B },
            new int[] { KH_ST_6_B },
            new int[] { KH_LN_0_B },
            new int[] { KH_LN_1_B },
            new int[] { KH_LN_2_B },
            new int[] { KH_LN_2_B },
            new int[] { KH_LN_3_B },
            new int[] { KH_LN_4_B },
            new int[] { KH_LN_5_B, KH_LN_6_B },
            new int[] { KH_LN_7_B },
            new int[] { OC_ST_4_B },
            new int[] { KH_ST_6_B },
            new int[] { OC_ST_1, OC_ST_2, OC_ST_3 },
            new int[] { KIO_LN_1_B },
            new int[] { KIO_LN_0_F, OC_LN_0 },
            new int[] { IC_ST_0 }
    };

    private static Map<Integer, List<Integer>> bfsShortestPaths(int start, int dest) {
        if (!(0 <= start && start <= 47 && 0 <= dest && dest <= 47))
            throw new IllegalArgumentException("Invalid start or destination.");
        if (start == OC_ST_0 || start == OC_ST_4 || dest == OC_ST_0 || dest == OC_ST_4)
            throw new IllegalArgumentException("May not start or stop at the double junction.");

        Map<Integer, List<Integer>> bestPrev = new LinkedHashMap<>();
        if (start == dest) {
            bestPrev.put(start, new ArrayList<>());
            return bestPrev;
        }

        TreeSet<Integer> q = new TreeSet<>();
        q.add(start);
        boolean shouldReturn = false;
        boolean[] stale = new boolean[70];
        stale[start] = true;

        while (!q.isEmpty()) {
            TreeSet<Integer> nextQ = new TreeSet<>();
            for (int current : q) {
                if (current == dest)
                    shouldReturn = true;
                for (int nxt : succ[current]) {
                    if (stale[nxt])
                        continue;
                    bestPrev.computeIfAbsent(nxt, k -> new ArrayList<>()).add(current);
                    nextQ.add(nxt);
                }
            }
            for (int current : q) {
                for (int nxt : succ[current])
                    stale[nxt] = true;
            }
            q = nextQ;
            if (shouldReturn)
                return bestPrev;
        }
        return bestPrev;
    }

    private static Map<Integer, List<Integer>> pruneToDest(Map<Integer, List<Integer>> bestPrev, int dest) {
        Set<Integer> keep = new HashSet<>();
        keep.add(dest);
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(dest);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            for (int prev : bestPrev.getOrDefault(node, Collections.emptyList())) {
                if (!keep.contains(prev)) {
                    keep.add(prev);
                    stack.push(prev);
                }
            }
        }
        Map<Integer, List<Integer>> result = new LinkedHashMap<>();
        for (int node : keep) {
            if (bestPrev.containsKey(node)) {
                List<Integer> parents = new ArrayList<>();
                for (int prev : bestPrev.get(node))
                    if (keep.contains(prev))
                        parents.add(prev);
                result.put(node, parents);
            }
        }
        return result;
    }

    private static Map<Integer, List<Integer>> reverseDag(Map<Integer, List<Integer>> prunedPrev, int start, int dest) {
        Map<Integer, List<Integer>> forward = new LinkedHashMap<>();
        for (int node : prunedPrev.keySet())
            forward.put(node, new ArrayList<>());
        forward.putIfAbsent(start, new ArrayList<>());

        for (Map.Entry<Integer, List<Integer>> e : prunedPrev.entrySet()) {
            int child = e.getKey();
            for (int parent : e.getValue())
                forward.computeIfAbsent(parent, k -> new ArrayList<>()).add(child);
        }
        forward.remove(dest);
        return forward;
    }

    // Main method to be exposed
    public static Map<Integer, List<Integer>> findShortestPaths(int start, int dest) {
        return reverseDag(pruneToDest(bfsShortestPaths(start, dest), dest), start, dest);
    }

    // Vibe-coded printing methods which serve to generate usable String representation if something is still wrong in this file.
    public static void printDagSimple(Map<Integer, List<Integer>> dag) {
        StringBuilder currStr = new StringBuilder("{");
        for (Map.Entry<Integer, List<Integer>> e : dag.entrySet()) {
            currStr.append(toStr[e.getKey()]).append(": [");
            for (int w : e.getValue())
                currStr.append(toStr[w]).append(", ");
            currStr.setLength(currStr.length() - 2);
            currStr.append("], ");
        }
        currStr.setLength(currStr.length() - 2);
        currStr.append("}");
        System.out.println(currStr);
    }

    public static void printDagVisual(Map<Integer, List<Integer>> dag) {
        for (Map.Entry<Integer, List<Integer>> e : dag.entrySet()) {
            System.out.println(toStr[e.getKey()]);
            List<Integer> nxtNodes = e.getValue();
            for (int i = 0; i < nxtNodes.size(); i++) {
                String connector = (i == nxtNodes.size() - 1) ? "\u2514\u2500>" : "\u251c\u2500>";
                System.out.println("  " + connector + " " + toStr[nxtNodes.get(i)]);
            }
        }
    }

    public static void printDag(Map<Integer, List<Integer>> dag) {
        List<Integer> nodes = new ArrayList<>();
        Set<Integer> seen = new HashSet<>();
        for (Map.Entry<Integer, List<Integer>> e : dag.entrySet()) {
            int node = e.getKey();
            if (!seen.contains(node)) {
                seen.add(node);
                nodes.add(node);
            }
            for (int s : e.getValue())
                if (!seen.contains(s)) {
                    seen.add(s);
                    nodes.add(s);
                }
        }

        Map<Integer, List<Integer>> children = new LinkedHashMap<>();
        for (int n : nodes)
            children.put(n, new ArrayList<>(dag.getOrDefault(n, Collections.emptyList())));

        Map<Integer, Integer> inDegree = new LinkedHashMap<>();
        for (int n : nodes)
            inDegree.put(n, 0);
        for (int n : nodes)
            for (int s : children.get(n))
                inDegree.put(s, inDegree.get(s) + 1);

        List<Integer> roots = new ArrayList<>();
        for (int n : nodes)
            if (inDegree.get(n) == 0)
                roots.add(n);

        Set<Integer> expanded = new HashSet<>();
        for (int i = 0; i < roots.size(); i++) {
            if (i > 0)
                System.out.println();
            emit(roots.get(i), "", true, true, children, expanded);
        }
    }

    private static void emit(int node, String prefix, boolean isLast, boolean isRoot,
            Map<Integer, List<Integer>> children, Set<Integer> expanded) {
        boolean already = expanded.contains(node) && !isRoot;
        String label = already ? toStr[node] + " (*)" : toStr[node];

        String childPrefix;
        if (isRoot) {
            System.out.println(label);
            childPrefix = "";
        } else {
            String connector = isLast ? "`- " : "|- ";
            System.out.println(prefix + connector + label);
            childPrefix = prefix + (isLast ? "  " : "| ");
        }

        if (already)
            return;
        expanded.add(node);

        List<Integer> kids = children.get(node);
        for (int i = 0; i < kids.size(); i++) {
            emit(kids.get(i), childPrefix, i == kids.size() - 1, false, children, expanded);
        }
    }
    
    // Methods for testing
    public static void calculateAllPossiblePaths() {
        for (int start = 0; start < 48; start++) {
            if (start == OC_ST_0 || start == OC_ST_4)
                continue;
            for (int dest = 0; dest < 48; dest++) {
                if (dest == OC_ST_0 || dest == OC_ST_4)
                    continue;
                System.out.println(findShortestPaths(start, dest));
            }
        }
    }

    public static void calculateAllUserViablePaths() {
        int[] nodes = {
                KH_ST_1_F, KH_ST_2_F, KH_ST_3_F, KH_ST_4_F, KH_ST_5_F,
                IC_ST_1, IC_ST_2, IC_ST_3, OC_ST_1, OC_ST_2, OC_ST_3
        };
        for (int start : nodes) {
            for (int dest : nodes) {
                System.out.println(findShortestPaths(start, dest));
            }
        }
    }
}
