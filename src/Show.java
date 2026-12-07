/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Part 2 subclass: Show. A performance may run whenever it has an operator,
 * regardless of whether anyone is waiting: an empty performance still counts
 * as one cycle. A show does not need to be inspected.
 */
public class Show extends Attraction{
    /**
     * Constructs a Show with its attraction details.
     *
     * @param attractionId unique show ID
     * @param attractionName display name of the show
     * @param maxPerCycle maximum visitors admitted per cycle
     * @param minAge minimum allowed visitor age
     * @param minHeightCm minimum allowed visitor height in centimetres
     */
    public Show(String attractionId, String attractionName, int maxPerCycle, int minAge, int minHeightCm) {
        super(attractionId, attractionName, maxPerCycle, minAge, minHeightCm);
    }

    /**
     * Show-specific cycle condition: an operator is required, but the waiting
     * queue state is ignored (the performance goes ahead even to an empty house).
     *
     * @return true if the show has an assigned operator
     */
    @Override
    public boolean canRunCycle() {
        Staff op = getAssignedOperator();
        boolean hasOperator = op != null;
        System.out.println("[SHOW-RUN-CONDITION-CHECK] hasOperator:" + hasOperator + " (ignores waiting-queue state)");
        return hasOperator;
    }
}
