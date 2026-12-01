import java.util.ArrayList;

/**
 * Stores exercise entries and reports training progress.
 *
 * @author Arjun Navnith
 * @version 1.0
 */
public class WorkoutTracker {
    private ArrayList<Exercise> entries;

    /**
     * Creates an empty tracker.
     */
    public WorkoutTracker() {
        entries = new ArrayList<Exercise>();
    }

    /**
     * Adds a completed exercise entry.
     *
     * @param exercise the exercise to store
     */
    public void addExercise(Exercise exercise) {
        if (exercise == null) {
            throw new IllegalArgumentException("Exercise cannot be null.");
        }
        entries.add(exercise);
    }

    /**
     * Prints all entries in the order they were logged.
     */
    public void showHistory() {
        if (entries.isEmpty()) {
            System.out.println("No workouts logged yet.");
            return;
        }
        for (int i = 0; i < entries.size(); i++) {
            System.out.println((i + 1) + ". " + entries.get(i));
        }
    }

    /**
     * Calculates total volume from all logged entries.
     *
     * @return total logged volume in pounds
     */
    public double getTotalVolume() {
        double total = 0;
        for (Exercise exercise : entries) {
            total += exercise.getVolume();
        }
        return total;
    }

    /**
     * Finds the most recent entry with a matching exercise name.
     * Searches backward and ignores capitalization.
     *
     * @param name exercise name to search for
     * @return most recent matching entry, or null if not found
     */
    public Exercise findLatest(String name) {
        for (int i = entries.size() - 1; i >= 0; i--) {
            Exercise current = entries.get(i);
            if (current.getName().equalsIgnoreCase(name.trim())) {
                return current;
            }
        }
        return null;
    }

    /**
     * Finds the heaviest weight logged for an exercise.
     * This represents the heaviest logged working weight, not a one-rep max.
     *
     * @param name exercise name
     * @return the heaviest matching entry, or null if none exists
     */
    public Exercise findHeaviest(String name) {
        Exercise heaviest = null;
        for (Exercise entry : entries) {
            if (entry.getName().equalsIgnoreCase(name.trim())) {
                if (heaviest == null || entry.getWeight() > heaviest.getWeight()) {
                    heaviest = entry;
                }
            }
        }
        return heaviest;
    }

    /**
     * Prints a comparison between the two most recent entries for an exercise.
     * A higher volume load is not always evidence of strength improvement.
     *
     * @param name exercise name
     */
    public void compareLatest(String name) {
        Exercise latest = null;
        Exercise previous = null;
        for (int i = entries.size() - 1; i >= 0; i--) {
            Exercise entry = entries.get(i);
            if (entry.getName().equalsIgnoreCase(name.trim())) {
                if (latest == null) {
                    latest = entry;
                } else {
                    previous = entry;
                    break;
                }
            }
        }
        if (latest == null) {
            System.out.println("No entries found for " + name + ".");
        } else if (previous == null) {
            System.out.println("Only one entry found; log another to compare.");
        } else {
            double change = latest.getVolume() - previous.getVolume();
            System.out.println("Previous: " + previous);
            System.out.println("Latest:   " + latest);
            System.out.printf("Volume change: %+.1f lb", change);
            if (previous.getVolume() > 0) {
                System.out.printf(" (%+.2f%%)",
                        change / previous.getVolume() * 100);
            }
            System.out.println();
        }
    }
}
