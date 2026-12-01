/**
 * Represents one exercise performed during a workout.
 *
 * @author Arjun Navnith
 * @version 1.0
 */
public class Exercise {
    private String name;
    private double weight;
    private int reps;
    private int sets;

    /**
     * Creates an exercise entry.
     *
     * @param name the exercise name
     * @param weight the weight used in pounds
     * @param reps the repetitions per set
     * @param sets the number of sets
     */
    public Exercise(String name, double weight, int reps, int sets) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Exercise name cannot be empty.");
        }
        if (!Double.isFinite(weight) || weight < 0 || reps <= 0 || sets <= 0) {
            throw new IllegalArgumentException("Weight must be nonnegative; reps and sets must be positive.");
        }
        this.name = name.trim();
        this.weight = weight;
        this.reps = reps;
        this.sets = sets;
    }

    /**
     * Returns the exercise name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns weight used per repetition.
     *
     * @return weight in pounds
     */
    public double getWeight() {
        return weight;
    }

    /**
     * Returns repetitions per set.
     *
     * @return repetitions
     */
    public int getReps() {
        return reps;
    }

    /**
     * Returns the number of sets.
     *
     * @return sets
     */
    public int getSets() {
        return sets;
    }

    /**
     * Calculates volume load (weight times reps times sets).
     *
     * @return volume in pounds
     */
    public double getVolume() {
        return weight * reps * sets;
    }

    /**
     * Returns a formatted exercise entry.
     *
     * @return formatted entry
     */
    @Override
    public String toString() {
        return String.format("%s: %.1f lb x %d reps x %d sets (volume: %.1f lb)",
                name, weight, reps, sets, getVolume());
    }
}
