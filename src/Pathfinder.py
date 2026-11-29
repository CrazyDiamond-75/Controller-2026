# GRAPH SETUP
# NODES
KH_ST_0: int = 0
KH_ST_1: int = 1
KH_ST_2: int = 2
KH_ST_3: int = 3
KH_ST_4: int = 4
KH_ST_5: int = 5
KH_ST_6: int = 6
KH_LN_0: int = 7
KH_LN_1: int = 8
KH_LN_2: int = 9
KH_LN_3: int = 10
KH_LN_4: int = 11
KH_LN_5: int = 12
KH_LN_6: int = 13
KH_LN_7: int = 14
KH_LN_8: int = 15
KIO_LN_0: int = 16
KIO_LN_1: int = 17
OC_ST_0: int = 18  # Should not be used in the constructed graph.
OC_ST_1: int = 19
OC_ST_2: int = 20
OC_ST_3: int = 21
OC_ST_4: int = 22  # ...
OC_LN_0: int = 23
OC_LN_1: int = 24
OC_LN_2: int = 25
OC_LN_3: int = 26
OC_LN_4: int = 27
OC_LN_5: int = 28
OC_JCT_0: int = 29
IC_JCT_0: int = 30
IC_LN_0: int = 31
IC_LN_1: int = 32
IC_LN_2: int = 33
IC_LN_3: int = 34
IC_LN_4: int = 35
IC_LN_5: int = 36
IC_ST_0: int = 37
IC_ST_1: int = 38
IC_ST_2: int = 39
IC_ST_3: int = 40
IC_ST_4: int = 41
IO_LN_0: int = 42
IO_LN_1: int = 43
IO_LN_2: int = 44
OI_LN_0: int = 45
OI_LN_1: int = 46
OI_LN_2: int = 47
OC_ST_0_S: int = 48  # Represents OC_ST_0 routing from OC_LN_5 or KIO_LN_1 onto OC_ST_+
OC_ST_0_N: int = 49  # Represents OC_ST_0 routing from IC_ST_4 onto KIO_LN_1
OC_ST_4_N: int = 50  # Represents OC_ST_4 routing from OC_ST_4 onto KIO_LN_0 or OC_LN_0
OC_ST_4_S: int = 51  # Represents OC_ST_4 routing from KIO_LN_0 onto IC_ST_0

# LABELS
# Maps integer to String for logging
to_str = {
    KH_ST_0: "KH_ST_0",
    KH_ST_1: "KH_ST_1",
    KH_ST_2: "KH_ST_2",
    KH_ST_3: "KH_ST_3",
    KH_ST_4: "KH_ST_4",
    KH_ST_5: "KH_ST_5",
    KH_ST_6: "KH_ST_6",
    KH_LN_0: "KH_LN_0",
    KH_LN_1: "KH_LN_1",
    KH_LN_2: "KH_LN_2",
    KH_LN_3: "KH_LN_3",
    KH_LN_4: "KH_LN_4",
    KH_LN_5: "KH_LN_5",
    KH_LN_6: "KH_LN_6",
    KH_LN_7: "KH_LN_7",
    KH_LN_8: "KH_LN_8",
    KIO_LN_0: "KIO_LN_0",
    KIO_LN_1: "KIO_LN_1",
    OC_ST_0: "OC_ST_0",
    OC_ST_1: "OC_ST_1",
    OC_ST_2: "OC_ST_2",
    OC_ST_3: "OC_ST_3",
    OC_ST_4: "OC_ST_4",
    OC_LN_0: "OC_LN_0",
    OC_LN_1: "OC_LN_1",
    OC_LN_2: "OC_LN_2",
    OC_LN_3: "OC_LN_3",
    OC_LN_4: "OC_LN_4",
    OC_LN_5: "OC_LN_5",
    OC_JCT_0: "OC_JCT_0",
    IC_JCT_0: "IC_JCT_0",
    IC_LN_0: "IC_LN_0",
    IC_LN_1: "IC_LN_1",
    IC_LN_2: "IC_LN_2",
    IC_LN_3: "IC_LN_3",
    IC_LN_4: "IC_LN_4",
    IC_LN_5: "IC_LN_5",
    IC_ST_0: "IC_ST_0",
    IC_ST_1: "IC_ST_1",
    IC_ST_2: "IC_ST_2",
    IC_ST_3: "IC_ST_3",
    IC_ST_4: "IC_ST_4",
    IO_LN_0: "IO_LN_0",
    IO_LN_1: "IO_LN_1",
    IO_LN_2: "IO_LN_2",
    OI_LN_0: "OI_LN_0",
    OI_LN_1: "OI_LN_1",
    OI_LN_2: "OI_LN_2",
    OC_ST_0_S: "OC_ST_0",  # Maybe change for debugging
    OC_ST_0_N: "OC_ST_0",
    OC_ST_4_N: "OC_ST_4",
    OC_ST_4_S: "OC_ST_4",
}

# EDGES
# Graph representation as (possible) successor list
# Maybe store succ as a list and not a dict, since our index is in `range(54)`.
succ: dict = {
    KH_ST_0: [KH_LN_8, KIO_LN_0, KH_ST_1, KH_ST_2, KH_ST_3, KH_ST_4, KH_ST_5],
    KH_ST_1: [KH_ST_0, KH_ST_6],
    KH_ST_2: [KH_ST_0, KH_ST_6],
    KH_ST_3: [KH_ST_0, KH_ST_6],
    KH_ST_4: [KH_ST_0, KH_ST_6],
    KH_ST_5: [KH_ST_0, KH_ST_6],
    KH_ST_6: [KH_ST_1, KH_ST_2, KH_ST_3, KH_ST_4, KH_ST_5, KH_LN_0, KIO_LN_1],
    KH_LN_0: [KH_ST_6, KH_LN_1],
    KH_LN_1: [KH_LN_0, KH_LN_2],
    KH_LN_2: [KH_LN_1, KH_LN_3, KH_LN_4],
    KH_LN_3: [KH_LN_2, KH_LN_5],
    KH_LN_4: [KH_LN_2, KH_LN_6],
    KH_LN_5: [KH_LN_3, KH_LN_7],
    KH_LN_6: [KH_LN_4, KH_LN_7],
    KH_LN_7: [KH_LN_5, KH_LN_6, KH_LN_8],
    KH_LN_8: [KH_LN_7, KH_ST_0],
    KIO_LN_0: [OC_ST_4_S, KH_ST_0],
    KIO_LN_1: [KH_ST_6, OC_ST_0_S],
    OC_ST_0: [],  # ...
    OC_ST_1: [OC_ST_4_N],
    OC_ST_2: [OC_ST_4_N],
    OC_ST_3: [OC_ST_4_N],
    OC_ST_4: [],  # ...
    OC_LN_0: [OC_JCT_0],
    OC_LN_1: [OC_LN_2],
    OC_LN_2: [OC_LN_3],
    OC_LN_3: [OC_LN_4],
    OC_LN_4: [OC_LN_5],
    OC_LN_5: [OC_ST_0_S],
    OC_JCT_0: [OI_LN_0, OC_LN_1],
    IC_JCT_0: [IC_LN_5, IO_LN_0],
    IC_LN_0: [IC_LN_1],
    IC_LN_1: [IC_LN_2],
    IC_LN_2: [IC_LN_3],
    IC_LN_3: [IC_LN_4],
    IC_LN_4: [IC_JCT_0],
    IC_LN_5: [IC_ST_0],
    IC_ST_0: [IC_ST_1, IC_ST_2, IC_ST_3],
    IC_ST_1: [IC_ST_4],
    IC_ST_2: [IC_ST_4],
    IC_ST_3: [IC_ST_4],
    IC_ST_4: [IC_LN_0, OC_ST_0_N],
    IO_LN_0: [IO_LN_1],
    IO_LN_1: [IO_LN_2],
    IO_LN_2: [OC_JCT_0],
    OI_LN_0: [OI_LN_1],
    OI_LN_1: [OI_LN_2],
    OI_LN_2: [IC_JCT_0],
    OC_ST_0_S: [OC_ST_1, OC_ST_2, OC_ST_3],  # Extra nodes here
    OC_ST_0_N: [KIO_LN_1],  # ...
    OC_ST_4_N: [KIO_LN_0, OC_LN_0],  # ...
    OC_ST_4_S: [IC_ST_0],  # ...
}

# Small check.
assert list(succ.keys()) == list(range(52))


def bfs_shortest_paths(start: int, dest: int) -> list:
    """
    Runs a BFS on the model railway graph to find a DAG forest which contains all shortest paths.
    """

    # Stays in this interval, as we don't want the user to differentiate between the two internal junction nodes.
    if not (0 <= start <= 47 and 0 <= dest <= 47):
        raise ValueError("Invalid start or destination.")

    if start in [OC_ST_0, OC_ST_4] or dest in [OC_ST_0, OC_ST_4]:
        raise ValueError("May not start or stop at the double junction.")

    if start == dest:
        return {start: []}

    # Use a set structure for O(1) search.
    q = {start}

    # Stores a list of very soon discovered parents
    best_prev = dict()
    # Turns true right as we found the destination,
    # but does not break such that all shortest paths are discovered.
    should_return = False

    # If the node has already been discovered.
    # Maybe also change to list later.
    stale = {v: False for v in range(52)}
    stale[start] = True

    while q:
        next_q = set()
        for current in q:
            # If we arrived, return after this iteration is done,
            # as they all have the same path length.
            if current == dest:
                should_return = True

            for nxt in succ[current]:
                # If the node has already been processed in an older iteration, skip it.
                if stale[nxt]:
                    continue

                if nxt not in best_prev:
                    best_prev[nxt] = [current]
                else:
                    best_prev[nxt].append(current)

                if nxt not in next_q:
                    next_q.add(nxt)

        # Now we have discovered all nodes reachable from here using all shortest paths, so we can mark them.
        for current in q:
            for nxt in succ[current]:
                stale[nxt] = True

        # Refresh the set for the next iteration
        q = next_q

        if should_return:
            return best_prev


def prune_to_dest(best_prev: dict, dest: int) -> dict:
    """
    Removes paths from DAG which do not originate from `dest`.
    """

    keep = {dest}
    stack = [dest]

    while stack:
        node = stack.pop()

        for prev in best_prev.get(node, []):
            if prev not in keep:
                keep.add(prev)
                stack.append(prev)

    return {
        node: [prev for prev in best_prev.get(node, []) if prev in keep]
        for node in keep
        if node in best_prev
    }


def reverse_dag(pruned_prev: dict, start: int, dest: int) -> dict:
    """
    Converts a DAG from `child -> parents` structure to `parent -> children` structure.
    """
    forward = {node: [] for node in pruned_prev}
    forward.setdefault(start, [])

    for child, parents in pruned_prev.items():
        for parent in parents:
            forward.setdefault(parent, []).append(child)

    forward.pop(dest)

    return forward


def find_shortest_paths(start: int, dest: int) -> dict:
    """
    Calculates a minimal DAG of which all traversals are shortest paths from `start` to `dest`.
    """
    return reverse_dag(
        prune_to_dest(bfs_shortest_paths(start, dest), dest), start, dest
    )


def print_dag_simple(dag: dict) -> None:
    """
    Equal to `print(dag)` but uses string notation for nodes.
    """
    global to_str

    curr_str = "{"
    for v, pre_v in dag.items():
        curr_str += to_str[v] + ": ["
        for w in pre_v:
            curr_str += to_str[w] + ", "
        curr_str = curr_str[: len(curr_str) - 2]  # Wonky, I know...
        curr_str += "], "
    curr_str = curr_str[: len(curr_str) - 2]  # ...
    curr_str += "}"

    print(curr_str)


# Vibecoded slop
def print_dag_visual(dag: dict) -> None:
    """
    Prints the DAG as a forest of `parent -> children` trees
    """
    global to_str

    for node, nxt_nodes in dag.items():
        print(to_str[node])
        for i, nxt_node in enumerate(nxt_nodes):
            connector = "└─>" if i == len(nxt_nodes) - 1 else "├─>"
            print(f"  {connector} {to_str[nxt_node]}")


# Vibecoded slop
def print_dag(dag: dict) -> None:
    """
    Prints the DAG as an indented tree.
    """
    # ---- 1. Collect all nodes, keeping a stable discovery order --------
    nodes = []
    seen = set()
    for node, succs in dag.items():
        if node not in seen:
            seen.add(node)
            nodes.append(node)
        for s in succs:
            if s not in seen:
                seen.add(s)
                nodes.append(s)

    children = {n: list(dag.get(n, [])) for n in nodes}

    # ---- 2. Find the roots (nodes with in-degree 0) --------------------
    in_degree = {n: 0 for n in nodes}
    for n in nodes:
        for s in children[n]:
            in_degree[s] += 1
    roots = [n for n in nodes if in_degree[n] == 0]

    # ---- 3. Render -----------------------------------------------------
    expanded = set()

    def emit(node, prefix, is_last, is_root):
        already = (node in expanded) and not is_root
        label = f"{to_str[node]} (*)" if already else to_str[node]

        if is_root:
            print(label)
            child_prefix = ""
        else:
            connector = "`- " if is_last else "|- "
            print(prefix + connector + label)
            child_prefix = prefix + ("   " if is_last else "|  ")

        if already:  # do not re-expand shared sub-tree
            return
        expanded.add(node)

        kids = children[node]
        for i, kid in enumerate(kids):
            emit(kid, child_prefix, i == len(kids) - 1, False)

    for i, root in enumerate(roots):
        if i:
            print()  # blank line between root trees
        emit(root, "", True, True)


def calculate_all_possible_paths() -> None:
    """
    Goes through all possible `(start, dest)` pairs and runs the main method.
    Thankfully, super fast. My machine averages to 0.047 seconds total runtime.
    """
    for start in range(48):
        if start in [OC_ST_0, OC_ST_4]:
            continue

        for dest in range(48):
            if dest in [OC_ST_0, OC_ST_4]:
                continue

            find_shortest_paths(start, dest)


# calculate_all_possible_paths()

# Produces a very funny path. But it is legal,
# even if it is quite mischievous...
#print_dag(find_shortest_paths(OC_ST_1, IC_ST_1))

# User-interactive test
start = globals()[input("Start: ")]
dest = globals()[input("Destination: ")]
print_dag(find_shortest_paths(start, dest))
