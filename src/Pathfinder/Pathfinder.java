package Pathfinder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Pathfinder {

    // Currently contains 52 nodes, which makes EnumSet use very fast RegularEnumSets.
    public enum Segment {
        // Forward direction nodes
        KH_ST_0_F,
        KH_ST_6_F,
        KH_LN_0_F,
        KH_LN_1_F,
        KH_LN_2_F,
        KH_LN_7_F,
        KH_LN_8_F,
        KIO_LN_0_F,
        KIO_LN_1_F,
        OC_LN_0,
        OC_LN_1,
        OC_LN_2,
        OC_LN_3,
        OC_LN_4,
        OC_LN_5,
        OC_JCT_0,
        IC_JCT_0,
        IC_LN_0,
        IC_LN_1,
        IC_LN_2,
        IC_LN_3,
        IC_LN_4,
        IC_LN_5,
        IC_ST_0,
        IC_ST_4,
        IO_LN_0,
        IO_LN_1,
        IO_LN_2,
        OI_LN_0,
        OI_LN_1,
        OI_LN_2,
        OC_ST_0_F,
        OC_ST_4_F,
        // Backwards nodes
        KH_ST_0_B,
        KH_ST_6_B,
        KH_LN_0_B,
        KH_LN_1_B,
        KH_LN_2_B,
        KH_LN_7_B,
        KH_LN_8_B,
        KIO_LN_0_B,
        KIO_LN_1_B,
        OC_ST_0_B,
        OC_ST_4_B,
        // Group nodes which are exposed to the user.
        KH_ST_F,
        KH_ST_B,
        KH_LN_F, // Do not expose these
        KH_LN_B, // ...
        IC_ST,
        OC_ST;

        // Represents Segments which the user should be able to access.
        public static final Set<Segment> USABLE = Collections
                .unmodifiableSet(EnumSet.of(KH_ST_F, KH_ST_B, IC_ST, OC_ST));

        public int toInterface() {
            return MAP_FOR_INTERFACE.get(this);
        }

        private final static EnumMap<Segment, Integer> MAP_FOR_INTERFACE = new EnumMap<>(Map.ofEntries(
                Map.entry(KH_ST_0_F, 0),
                Map.entry(KH_ST_0_B, 0),
                Map.entry(KH_ST_6_F, 6),
                Map.entry(KH_ST_6_B, 6),
                Map.entry(KH_LN_0_F, 7),
                Map.entry(KH_LN_0_B, 7),
                Map.entry(KH_LN_1_F, 8),
                Map.entry(KH_LN_1_B, 8),
                Map.entry(KH_LN_2_F, 9),
                Map.entry(KH_LN_2_B, 9),
                Map.entry(KH_LN_7_F, 14),
                Map.entry(KH_LN_7_B, 14),
                Map.entry(KH_LN_8_F, 15),
                Map.entry(KH_LN_8_B, 15),
                Map.entry(KIO_LN_0_F, 16),
                Map.entry(KIO_LN_0_B, 16),
                Map.entry(KIO_LN_1_F, 17),
                Map.entry(KIO_LN_1_B, 17),
                Map.entry(OC_ST_0_F, 18),
                Map.entry(OC_ST_0_B, 18),
                Map.entry(OC_ST_4_F, 22),
                Map.entry(OC_ST_4_B, 22),
                Map.entry(OC_LN_0, 23),
                Map.entry(OC_LN_1, 24),
                Map.entry(OC_LN_2, 25),
                Map.entry(OC_LN_3, 26),
                Map.entry(OC_LN_4, 27),
                Map.entry(OC_LN_5, 28),
                Map.entry(OC_JCT_0, 29),
                Map.entry(IC_JCT_0, 30),
                Map.entry(IC_LN_0, 31),
                Map.entry(IC_LN_1, 32),
                Map.entry(IC_LN_2, 33),
                Map.entry(IC_LN_3, 34),
                Map.entry(IC_LN_4, 35),
                Map.entry(IC_LN_5, 36),
                Map.entry(IC_ST_0, 37),
                Map.entry(IC_ST_4, 41),
                Map.entry(IO_LN_0, 42),
                Map.entry(IO_LN_1, 43),
                Map.entry(IO_LN_2, 44),
                Map.entry(OI_LN_0, 45),
                Map.entry(OI_LN_1, 46),
                Map.entry(OI_LN_2, 47),
                Map.entry(KH_ST_F, 100), // 3 digits to make it obvious for the controller.
                Map.entry(KH_ST_B, 101),
                Map.entry(KH_LN_F, 102),
                Map.entry(KH_LN_B, 103),
                Map.entry(IC_ST, 104),
                Map.entry(OC_ST, 105)
        ));

        // Test to check if the map is total.
        /*
        static {
            for (Segment seg : Segment.values()) {
                if (!MAP_FOR_INTERFACE.containsKey(seg))
                    throw new AssertionError(seg.toString() + " to Integer conversion not implemented");
            }
        }
         */
    }

    private static final Map<Segment, Segment[]> succ = new EnumMap<>(Map.ofEntries(
            Map.entry(Segment.KH_ST_0_F, new Segment[]{Segment.KH_ST_F}),
            Map.entry(Segment.KH_ST_6_F, new Segment[]{Segment.KH_LN_0_F, Segment.KIO_LN_1_F}),
            Map.entry(Segment.KH_LN_0_F, new Segment[]{Segment.KH_LN_1_F}),
            Map.entry(Segment.KH_LN_1_F, new Segment[]{Segment.KH_LN_2_F}),
            Map.entry(Segment.KH_LN_2_F, new Segment[]{Segment.KH_LN_F}),
            Map.entry(Segment.KH_LN_7_F, new Segment[]{Segment.KH_LN_8_F}),
            Map.entry(Segment.KH_LN_8_F, new Segment[]{Segment.KH_ST_0_F}),
            Map.entry(Segment.KIO_LN_0_F, new Segment[]{Segment.KH_ST_0_F}),
            Map.entry(Segment.KIO_LN_1_F, new Segment[]{Segment.OC_ST_0_F}),
            Map.entry(Segment.OC_LN_0, new Segment[]{Segment.OC_JCT_0}),
            Map.entry(Segment.OC_LN_1, new Segment[]{Segment.OC_LN_2}),
            Map.entry(Segment.OC_LN_2, new Segment[]{Segment.OC_LN_3}),
            Map.entry(Segment.OC_LN_3, new Segment[]{Segment.OC_LN_4}),
            Map.entry(Segment.OC_LN_4, new Segment[]{Segment.OC_LN_5}),
            Map.entry(Segment.OC_LN_5, new Segment[]{Segment.OC_ST_0_F}),
            Map.entry(Segment.OC_JCT_0, new Segment[]{Segment.OI_LN_0, Segment.OC_LN_1}),
            Map.entry(Segment.IC_JCT_0, new Segment[]{Segment.IC_LN_5, Segment.IO_LN_0}),
            Map.entry(Segment.IC_LN_0, new Segment[]{Segment.IC_LN_1}),
            Map.entry(Segment.IC_LN_1, new Segment[]{Segment.IC_LN_2}),
            Map.entry(Segment.IC_LN_2, new Segment[]{Segment.IC_LN_3}),
            Map.entry(Segment.IC_LN_3, new Segment[]{Segment.IC_LN_4}),
            Map.entry(Segment.IC_LN_4, new Segment[]{Segment.IC_JCT_0}),
            Map.entry(Segment.IC_LN_5, new Segment[]{Segment.IC_ST_0}),
            Map.entry(Segment.IC_ST_0, new Segment[]{Segment.IC_ST}),
            Map.entry(Segment.IC_ST_4, new Segment[]{Segment.IC_LN_0, Segment.OC_ST_0_B}),
            Map.entry(Segment.IO_LN_0, new Segment[]{Segment.IO_LN_1}),
            Map.entry(Segment.IO_LN_1, new Segment[]{Segment.IO_LN_2}),
            Map.entry(Segment.IO_LN_2, new Segment[]{Segment.OC_JCT_0}),
            Map.entry(Segment.OI_LN_0, new Segment[]{Segment.OI_LN_1}),
            Map.entry(Segment.OI_LN_1, new Segment[]{Segment.OI_LN_2}),
            Map.entry(Segment.OI_LN_2, new Segment[]{Segment.IC_JCT_0}),
            Map.entry(Segment.KH_ST_0_B, new Segment[]{Segment.KH_LN_8_B, Segment.KIO_LN_0_B}),
            Map.entry(Segment.KH_ST_6_B, new Segment[]{Segment.KH_ST_B}),
            Map.entry(Segment.KH_LN_0_B, new Segment[]{Segment.KH_ST_6_B}),
            Map.entry(Segment.KH_LN_1_B, new Segment[]{Segment.KH_LN_0_B}),
            Map.entry(Segment.KH_LN_2_B, new Segment[]{Segment.KH_LN_1_B}),
            Map.entry(Segment.KH_LN_7_B, new Segment[]{Segment.KH_LN_B}),
            Map.entry(Segment.KH_LN_8_B, new Segment[]{Segment.KH_LN_7_B}),
            Map.entry(Segment.KIO_LN_0_B, new Segment[]{Segment.OC_ST_4_B}),
            Map.entry(Segment.KIO_LN_1_B, new Segment[]{Segment.KH_ST_6_B}),
            Map.entry(Segment.OC_ST_0_F, new Segment[]{Segment.OC_ST}),
            Map.entry(Segment.OC_ST_0_B, new Segment[]{Segment.KIO_LN_1_B}),
            Map.entry(Segment.OC_ST_4_F, new Segment[]{Segment.KIO_LN_0_F, Segment.OC_LN_0}),
            Map.entry(Segment.OC_ST_4_B, new Segment[]{Segment.IC_ST_0}),
            Map.entry(Segment.KH_ST_F, new Segment[]{Segment.KH_ST_6_F}),
            Map.entry(Segment.KH_ST_B, new Segment[]{Segment.KH_ST_0_B}),
            Map.entry(Segment.KH_LN_F, new Segment[]{Segment.KH_LN_7_F}),
            Map.entry(Segment.KH_LN_B, new Segment[]{Segment.KH_LN_2_B}),
            Map.entry(Segment.IC_ST, new Segment[]{Segment.IC_ST_4}),
            Map.entry(Segment.OC_ST, new Segment[]{Segment.OC_ST_4_F})
    )
    );

    private static Map<Segment, List<Segment>> bfsShortestPaths(Segment start, Segment dest) {
        if (!(Segment.USABLE.containsAll(EnumSet.of(start, dest)))) {
            throw new IllegalArgumentException("Not allowed start or destination.");
        }

        // Stores the DAG later, iteratively built.
        Map<Segment, List<Segment>> bestPrev = new LinkedHashMap<>();

        // Stores to be processed nodes.
        EnumSet<Segment> queue = EnumSet.of(start);
        // Counts the current depth
        int depth = 0;
        // Stores if the node was already discovered by the search.
        EnumSet<Segment> visited = EnumSet.of(start);

        while (!queue.isEmpty()) {
            EnumSet<Segment> nextQueue = EnumSet.noneOf(Segment.class);
            for (Segment current : queue) {
                for (Segment nxt : succ.get(current)) {
                    // We want to allow any discovery of dest.
                    if (nxt != dest && visited.contains(nxt)) {
                        continue;
                    }
                    bestPrev.computeIfAbsent(nxt, k -> new ArrayList<>()).add(current);
                    nextQueue.add(nxt);
                }
            }

            if (nextQueue.contains(dest)) {
                return bestPrev;
            }

            visited.addAll(nextQueue);

            queue = nextQueue;
            depth++;
            // System.out.println(depth);
        }
        // Upon reaching this, we already know there is no path, which should never happen.
        throw new RuntimeException(String.format("Path not found from %s to %s", start, dest));
    }

    private static Map<Segment, List<Segment>> pruneToDest(Map<Segment, List<Segment>> bestPrev, Segment dest) {
        EnumSet<Segment> keep = EnumSet.noneOf(Segment.class);
        keep.add(dest);
        Deque<Segment> stack = new ArrayDeque<>();
        stack.push(dest);
        while (!stack.isEmpty()) {
            Segment node = stack.pop();
            for (Segment prev : bestPrev.getOrDefault(node, Collections.emptyList())) {
                if (!keep.contains(prev)) {
                    keep.add(prev);
                    stack.push(prev);
                }
            }
        }
        Map<Segment, List<Segment>> result = new LinkedHashMap<>();
        for (Segment node : keep) {
            if (bestPrev.containsKey(node)) {
                List<Segment> parents = new ArrayList<>();
                for (Segment prev : bestPrev.get(node)) {
                    if (keep.contains(prev)) {
                        parents.add(prev);
                    }
                }
                result.put(node, parents);
            }
        }
        return result;
    }

    private static Map<Segment, List<Segment>> reverseDag(Map<Segment, List<Segment>> prunedPrev, Segment start,
            Segment dest) {
        Map<Segment, List<Segment>> forward = new LinkedHashMap<>();
        for (Segment node : prunedPrev.keySet()) {
            forward.put(node, new ArrayList<>());
        }
        forward.putIfAbsent(start, new ArrayList<>());

        for (Map.Entry<Segment, List<Segment>> e : prunedPrev.entrySet()) {
            Segment child = e.getKey();
            for (Segment parent : e.getValue()) {
                forward.computeIfAbsent(parent, k -> new ArrayList<>()).add(child);
            }
        }
        forward.remove(dest);
        return forward;
    }

    private static final Map<Segment, List<Segment>> KH_ST_LOOP_F = Map.of(
            // Segment.KH_ST_F, List.of(Segment.KH_ST_6_F),
            Segment.KH_ST_6_F, List.of(Segment.KH_LN_0_F),
            Segment.KH_LN_0_F, List.of(Segment.KH_LN_1_F),
            Segment.KH_LN_1_F, List.of(Segment.KH_LN_2_F),
            Segment.KH_LN_2_F, List.of(Segment.KH_LN_F),
            Segment.KH_LN_F, List.of(Segment.KH_LN_7_F),
            Segment.KH_LN_7_F, List.of(Segment.KH_LN_8_F),
            Segment.KH_LN_8_F, List.of(Segment.KH_ST_0_F),
            Segment.KH_ST_0_F, List.of(Segment.KH_ST_F)
    );

    private static final Map<Segment, List<Segment>> KH_ST_LOOP_B = Map.of(
            // Segment.KH_ST_B, List.of(Segment.KH_ST_0_B),
            Segment.KH_ST_0_B, List.of(Segment.KH_LN_8_B),
            Segment.KH_LN_8_B, List.of(Segment.KH_LN_7_B),
            Segment.KH_LN_7_B, List.of(Segment.KH_LN_B),
            Segment.KH_LN_B, List.of(Segment.KH_LN_2_B),
            Segment.KH_LN_2_B, List.of(Segment.KH_LN_1_B),
            Segment.KH_LN_1_B, List.of(Segment.KH_LN_0_B),
            Segment.KH_LN_0_B, List.of(Segment.KH_ST_6_B),
            Segment.KH_ST_6_B, List.of(Segment.KH_ST_B)
    );

    // Main method to be exposed
    public static Map<Segment, List<Segment>> findShortestPaths(Segment start, Segment dest) {
        // Hardcoded paths because the shortest paths use the outer and inner circle.
        // While being faster, they can't buffer trains that well, and we want KHP to stay on the KHP.
        if (start == Segment.KH_ST_F && dest == Segment.KH_ST_F) {
            return KH_ST_LOOP_F;
        } else if (start == Segment.KH_ST_B && dest == Segment.KH_ST_B) {
            return KH_ST_LOOP_B;
        } else {
            return reverseDag(pruneToDest(bfsShortestPaths(start, dest), dest), start, dest);
        }
    }

    // Vibe-coded printing methods which serve to generate usable String
    // representation if something is still wrong in this file.
    public static void printDagSimple(Map<Segment, List<Segment>> dag) {
        StringBuilder currStr = new StringBuilder("{");
        for (Map.Entry<Segment, List<Segment>> e : dag.entrySet()) {
            currStr.append(e.getKey()).append(": [");
            for (Segment w : e.getValue()) {
                currStr.append(w).append(", ");
            }
            currStr.setLength(currStr.length() - 2);
            currStr.append("], ");
        }
        currStr.setLength(currStr.length() - 2);
        currStr.append("}");
        System.out.println(currStr);
    }

    public static void printDagVisual(Map<Segment, List<Segment>> dag) {
        for (Map.Entry<Segment, List<Segment>> e : dag.entrySet()) {
            System.out.println(e.getKey());
            List<Segment> nxtNodes = e.getValue();
            for (int i = 0; i < nxtNodes.size(); i++) {
                String connector = (i == nxtNodes.size() - 1) ? "\u2514\u2500>" : "\u251c\u2500>";
                System.out.println("  " + connector + " " + nxtNodes.get(i));
            }
        }
    }

    public static void printDag(Map<Segment, List<Segment>> dag) {
        List<Segment> nodes = new ArrayList<>();
        Set<Segment> seen = new HashSet<>();
        for (Map.Entry<Segment, List<Segment>> e : dag.entrySet()) {
            Segment node = e.getKey();
            if (!seen.contains(node)) {
                seen.add(node);
                nodes.add(node);
            }
            for (Segment s : e.getValue()) {
                if (!seen.contains(s)) {
                    seen.add(s);
                    nodes.add(s);
                }
            }
        }

        Map<Segment, List<Segment>> children = new LinkedHashMap<>();
        for (Segment n : nodes) {
            children.put(n, new ArrayList<>(dag.getOrDefault(n, Collections.emptyList())));
        }

        Map<Segment, Integer> inDegree = new LinkedHashMap<>();
        for (Segment n : nodes) {
            inDegree.put(n, 0);
        }
        for (Segment n : nodes) {
            for (Segment s : children.get(n)) {
                inDegree.put(s, inDegree.get(s) + 1);
            }
        }

        List<Segment> roots = new ArrayList<>();
        for (Segment n : nodes) {
            if (inDegree.get(n) == 0) {
                roots.add(n);
            }
        }

        Set<Segment> expanded = new HashSet<>();
        for (int i = 0; i < roots.size(); i++) {
            if (i > 0) {
                System.out.println();
            }
            emit(roots.get(i), "", true, true, children, expanded);
        }
    }

    private static void emit(Segment node, String prefix, boolean isLast, boolean isRoot,
            Map<Segment, List<Segment>> children, Set<Segment> expanded) {
        boolean already = expanded.contains(node) && !isRoot;
        String label = already ? node + " (*)" : node.toString();

        String childPrefix;
        if (isRoot) {
            System.out.println(label);
            childPrefix = "";
        } else {
            String connector = isLast ? "`- " : "|- ";
            System.out.println(prefix + connector + label);
            childPrefix = prefix + (isLast ? "  " : "| ");
        }

        if (already) {
            return;
        }
        expanded.add(node);

        List<Segment> kids = children.get(node);
        for (int i = 0; i < kids.size(); i++) {
            emit(kids.get(i), childPrefix, i == kids.size() - 1, false, children, expanded);
        }
    }

    // Methods for testing
    public static void calculateAllPossiblePaths() {
        for (Segment start : Segment.values()) {
            for (Segment dest : Segment.values()) {
                System.out.println(findShortestPaths(start, dest));
            }
        }

    }

    public static void calculateAllUserViablePaths() {
        for (Segment start : Segment.USABLE) {
            for (Segment dest : Segment.USABLE) {
                System.out.println(findShortestPaths(start, dest));
            }
        }
    }
}
