package Pathfinder;

import java.util.*;

import Pathfinder.Pathfinder.Segment;

public class Main {
    public static void main(String[] args) {
        // Pathfinder.calculate_all_possible_paths()
        // Pathfinder.calculate_all_user_viable_paths()

        // Produces a very funny path. But it is legal,
        // even if it is quite mischievous...
        // Pathfinder.printDag(Pathfinder.findShortestPaths(Pathfinder.OC_ST_1, Pathfinder.IC_ST_1));

        // User-interactive test, very safe I know.        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Start: ");
        Segment start = Segment.valueOf(scanner.nextLine().trim());
        System.out.print("Destination: ");
        Segment dest = Segment.valueOf(scanner.nextLine().trim());
        scanner.close();

        Pathfinder.printDag(Pathfinder.findShortestPaths(start, dest));
    }
}
