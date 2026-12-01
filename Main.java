import java.util.Scanner;

/**
 * Provides a console interface for a simple workout volume tracker.
 *
 * @author Arjun Navnith
 * @version 1.0
 */
public class Main {
    /**
     * Runs the workout tracking application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WorkoutTracker tracker = new WorkoutTracker();
        boolean running = true;

        while (running) {
            System.out.println("\n===== WORKOUT VOLUME TRACKER =====");
            System.out.println("1. Log an exercise");
            System.out.println("2. View workout history");
            System.out.println("3. View total volume");
            System.out.println("4. Compare two latest sessions for an exercise");
            System.out.println("5. View heaviest logged weight for an exercise");
            System.out.println("6. Exit");
            int choice = readInt(scanner, "Choose an option: ", 1);

            switch (choice) {
            case 1:
                String exerciseName = readName(scanner, "Exercise name: ");
                double weight = readDouble(scanner, "Weight in pounds: ", 0);
                int reps = readInt(scanner, "Reps per set: ", 1);
                int sets = readInt(scanner, "Number of sets: ", 1);
                Exercise entry = new Exercise(exerciseName, weight, reps, sets);
                tracker.addExercise(entry);
                System.out.println("Logged: " + entry);
                break;
            case 2:
                tracker.showHistory();
                break;
            case 3:
                System.out.printf("Total volume logged: %.1f lb%n", tracker.getTotalVolume());
                break;
            case 4:
                tracker.compareLatest(readName(scanner, "Exercise to compare: "));
                break;
            case 5:
                String name = readName(scanner, "Exercise name: ");
                Exercise best = tracker.findHeaviest(name);
                if (best == null) {
                    System.out.println("No entries found for " + name + ".");
                } else {
                    System.out.println("Heaviest logged entry: " + best);
                }
                break;
            case 6:
                running = false;
                System.out.println("Goodbye! Workouts are not saved after exiting.");
                break;
            default:
                System.out.println("Please choose a number from 1 to 6.");
            }
        }
        scanner.close();
    }

    /**
     * Reads a nonempty name from the console.
     *
     * @param scanner input scanner
     * @param prompt prompt to print
     * @return nonempty name
     */
    private static String readName(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Please enter a name.");
        }
    }

    /**
     * Reads an integer not smaller than the minimum.
     *
     * @param scanner input scanner
     * @param prompt prompt to print
     * @param minimum smallest allowed value
     * @return validated integer
     */
    private static int readInt(Scanner scanner, String prompt, int minimum) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= minimum) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // The error message below also handles non-numeric input.
            }
            System.out.println("Enter a whole number of at least " + minimum + ".");
        }
    }

    /**
     * Reads a finite decimal value not smaller than the minimum.
     *
     * @param scanner input scanner
     * @param prompt prompt to print
     * @param minimum smallest allowed value
     * @return validated decimal value
     */
    private static double readDouble(Scanner scanner, String prompt, double minimum) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (Double.isFinite(value) && value >= minimum) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // The error message below also handles non-numeric input.
            }
            System.out.println("Enter a valid number of at least " + minimum + ".");
        }
    }
}
