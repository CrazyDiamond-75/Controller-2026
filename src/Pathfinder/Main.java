package Pathfinder;

import java.util.Scanner;

import Pathfinder.Pathfinder.Segment;

public class Main {

    public static void main(String[] args) {
        // Pathfinder.calculate_all_possible_paths()
        // Pathfinder.calculate_all_user_viable_paths()

        // Pathfinder.printDag(Pathfinder.findShortestPaths(Pathfinder.OC_ST_1, Pathfinder.IC_ST_1));
        // Prints out the number of nodes in the internal graph.
        // System.out.println(Segment.values().length);

        // User-interactive test
        Scanner scanner = new Scanner(System.in);
        System.out.print("Start: ");
        Segment start = Segment.valueOf(scanner.nextLine().trim());
        System.out.println();

        System.out.print("Destination: ");
        Segment dest = Segment.valueOf(scanner.nextLine().trim());
        System.out.println();

        scanner.close();

        Pathfinder.printDag(Pathfinder.findShortestPaths(start, dest));
    }
}
