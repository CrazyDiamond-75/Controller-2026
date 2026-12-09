# GRAPH SETUP

# Normal valid nodes. If they have two possible driving directions, we consider the forward direction here.
KH_ST_0_F: int = 0
KH_ST_1_F: int = 1
KH_ST_2_F: int = 2
KH_ST_3_F: int = 3
KH_ST_4_F: int = 4
KH_ST_5_F: int = 5
KH_ST_6_F: int = 6
KH_LN_0_F: int = 7
KH_LN_1_F: int = 8
KH_LN_2_F: int = 9
KH_LN_3_F: int = 10
KH_LN_4_F: int = 11
KH_LN_5_F: int = 12
KH_LN_6_F: int = 13
KH_LN_7_F: int = 14
KH_LN_8_F: int = 15
KIO_LN_0_F: int = 16
KIO_LN_1_F: int = 17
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

# Extra nodes to fix BFS problems
KH_ST_0_B: int = 48
KH_ST_1_B: int = 49
KH_ST_2_B: int = 50
KH_ST_3_B: int = 51
KH_ST_4_B: int = 52
KH_ST_5_B: int = 53
KH_ST_6_B: int = 54
KH_LN_0_B: int = 55
KH_LN_1_B: int = 56
KH_LN_2_B: int = 57
KH_LN_3_B: int = 58
KH_LN_4_B: int = 59
KH_LN_5_B: int = 60
KH_LN_6_B: int = 61
KH_LN_7_B: int = 62
KH_LN_8_B: int = 63
KIO_LN_0_B: int = 64
KIO_LN_1_B: int = 65
OC_ST_0_F: int = 66  # Represents OC_ST_0 routing from OC_LN_5 or KIO_LN_1 onto OC_ST_+
OC_ST_0_B: int = 67  # Represents OC_ST_0 routing from IC_ST_4 onto KIO_LN_1
OC_ST_4_F: int = 68  # Represents OC_ST_4 routing from OC_ST_4 onto KIO_LN_0 or OC_LN_0
OC_ST_4_B: int = 69  # Represents OC_ST_4 routing from KIO_LN_0 onto IC_ST_0

# LABELS
# Maps integer to String for logging
to_str = {
    KH_ST_0_F: "KH_ST_0",
    KH_ST_1_F: "KH_ST_1",
    KH_ST_2_F: "KH_ST_2",
    KH_ST_3_F: "KH_ST_3",
    KH_ST_4_F: "KH_ST_4",
    KH_ST_5_F: "KH_ST_5",
    KH_ST_6_F: "KH_ST_6",
    KH_LN_0_F: "KH_LN_0",
    KH_LN_1_F: "KH_LN_1",
    KH_LN_2_F: "KH_LN_2",
    KH_LN_3_F: "KH_LN_3",
    KH_LN_4_F: "KH_LN_4",
    KH_LN_5_F: "KH_LN_5",
    KH_LN_6_F: "KH_LN_6",
    KH_LN_7_F: "KH_LN_7",
    KH_LN_8_F: "KH_LN_8",
    KIO_LN_0_F: "KIO_LN_0",
    KIO_LN_1_F: "KIO_LN_1",
    KH_ST_0_B: "KH_ST_0",  # Maybe give front and back version other labels for now.
    KH_ST_1_B: "KH_ST_1",
    KH_ST_2_B: "KH_ST_2",
    KH_ST_3_B: "KH_ST_3",
    KH_ST_4_B: "KH_ST_4",
    KH_ST_5_B: "KH_ST_5",
    KH_ST_6_B: "KH_ST_6",
    KH_LN_0_B: "KH_LN_0",
    KH_LN_1_B: "KH_LN_1",
    KH_LN_2_B: "KH_LN_2",
    KH_LN_3_B: "KH_LN_3",
    KH_LN_4_B: "KH_LN_4",
    KH_LN_5_B: "KH_LN_5",
    KH_LN_6_B: "KH_LN_6",
    KH_LN_7_B: "KH_LN_7",
    KH_LN_8_B: "KH_LN_8",
    KIO_LN_0_B: "KIO_LN_0",
    KIO_LN_1_B: "KIO_LN_1",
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
    OC_ST_0_F: "OC_ST_0",  # Maybe change for debugging
    OC_ST_0_B: "OC_ST_0",
    OC_ST_4_F: "OC_ST_4",
    OC_ST_4_B: "OC_ST_4",
}

# EDGES
# Graph representation as (possible) successor list
# Maybe store succ as a list and not a dict, since our index is in `range(54)`.
succ: dict = {
    KH_ST_0_F: [KIO_LN_0_F, KH_ST_1_F, KH_ST_2_F, KH_ST_3_F, KH_ST_4_F, KH_ST_5_F],
    KH_ST_1_F: [KH_ST_6_F],
    KH_ST_2_F: [KH_ST_6_F],
    KH_ST_3_F: [KH_ST_6_F],
    KH_ST_4_F: [KH_ST_6_F],
    KH_ST_5_F: [KH_ST_6_F],
    KH_ST_6_F: [KH_LN_0_F, KIO_LN_1_F],
    KH_LN_0_F: [KH_LN_1_F],
    KH_LN_1_F: [KH_LN_2_F],
    KH_LN_2_F: [KH_LN_3_F, KH_LN_4_F],
    KH_LN_3_F: [KH_LN_5_F],
    KH_LN_4_F: [KH_LN_6_F],
    KH_LN_5_F: [KH_LN_7_F],
    KH_LN_6_F: [KH_LN_7_F],
    KH_LN_7_F: [KH_LN_8_F],
    KH_LN_8_F: [KH_ST_0_F],
    KIO_LN_0_F: [KH_ST_0_F],
    KIO_LN_1_F: [OC_ST_0_F],
    OC_ST_0: [],  # ...
    OC_ST_1: [OC_ST_4_F],
    OC_ST_2: [OC_ST_4_F],
    OC_ST_3: [OC_ST_4_F],
    OC_ST_4: [],  # ...
    OC_LN_0: [OC_JCT_0],
    OC_LN_1: [OC_LN_2],
    OC_LN_2: [OC_LN_3],
    OC_LN_3: [OC_LN_4],
    OC_LN_4: [OC_LN_5],
    OC_LN_5: [OC_ST_0_F],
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
    IC_ST_4: [IC_LN_0, OC_ST_0_B],
    IO_LN_0: [IO_LN_1],
    IO_LN_1: [IO_LN_2],
    IO_LN_2: [OC_JCT_0],
    OI_LN_0: [OI_LN_1],
    OI_LN_1: [OI_LN_2],
    OI_LN_2: [IC_JCT_0],
    # Extra nodes here
    KH_ST_0_B: [KH_LN_8_B, KIO_LN_0_B],
    KH_ST_1_B: [KH_ST_0_B],
    KH_ST_2_B: [KH_ST_0_B],
    KH_ST_3_B: [KH_ST_0_B],
    KH_ST_4_B: [KH_ST_0_B],
    KH_ST_5_B: [KH_ST_0_B],
    KH_ST_6_B: [KH_ST_1_B, KH_ST_2_B, KH_ST_3_B, KH_ST_4_B, KH_ST_5_B],
    KH_LN_0_B: [KH_ST_6_B],
    KH_LN_1_B: [KH_LN_0_B],
    KH_LN_2_B: [KH_LN_1_B],
    KH_LN_3_B: [KH_LN_2_B],
    KH_LN_4_B: [KH_LN_2_B],
    KH_LN_5_B: [KH_LN_3_B],
    KH_LN_6_B: [KH_LN_4_B],
    KH_LN_7_B: [KH_LN_5_B, KH_LN_6_B],
    KH_LN_8_B: [KH_LN_7_B],
    KIO_LN_0_B: [OC_ST_4_B],
    KIO_LN_1_B: [KH_ST_6_B],
    OC_ST_0_F: [OC_ST_1, OC_ST_2, OC_ST_3],
    OC_ST_0_B: [KIO_LN_1_B],  # ...
    OC_ST_4_F: [KIO_LN_0_F, OC_LN_0],  # ...
    OC_ST_4_B: [IC_ST_0],  # ...
}

# Small check.
assert list(succ.keys()) == list(range(70))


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
    stale = {v: False for v in range(70)}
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
    Thankfully, super fast. My machine averages to 0.053 seconds total runtime.
    """
    for start in range(48):
        if start in [OC_ST_0, OC_ST_4]:
            continue

        for dest in range(48):
            if dest in [OC_ST_0, OC_ST_4]:
                continue

            res = find_shortest_paths(start, dest)
            print(res)
            # To compare with Java version
            # print("{", end="")
            # for i, (parent, children) in enumerate(res.items()):
            #     print(f"{parent}={children}", end="")
            #     if i < len(res.items()) - 1:
            #         print(", ", end="")
            # print("}")


def calculate_all_user_viable_paths() -> None:
    for start in [
        KH_ST_1_F,
        KH_ST_2_F,
        KH_ST_3_F,
        KH_ST_4_F,
        KH_ST_5_F,
        IC_ST_1,
        IC_ST_2,
        IC_ST_3,
        OC_ST_1,
        OC_ST_2,
        OC_ST_3,
    ]:
        for dest in [
            KH_ST_1_F,
            KH_ST_2_F,
            KH_ST_3_F,
            KH_ST_4_F,
            KH_ST_5_F,
            IC_ST_1,
            IC_ST_2,
            IC_ST_3,
            OC_ST_1,
            OC_ST_2,
            OC_ST_3,
        ]:
            print(find_shortest_paths(start, dest))


calculate_all_possible_paths()
exit(0)
# calculate_all_user_viable_paths()

# Produces a very funny path. But it is legal,
# even if it is quite mischievous...
# print_dag(find_shortest_paths(OC_ST_1, IC_ST_1))

# User-interactive test, very safe I know.
start = globals()[input("Start: ")]
dest = globals()[input("Destination: ")]
print_dag(find_shortest_paths(start, dest))
