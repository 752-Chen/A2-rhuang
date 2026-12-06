/**
 * 
 * Show
 */
public class Show extends Attraction{
    public Show(String attractionId, String attractionName, int maxPerCycle, int minAge, int minHeightCm) {
        super(attractionId, attractionName, maxPerCycle, minAge, minHeightCm);
}

    @Override 
    public boolean canRunCycle() {
        Staff op = getAssignedOperator();
        boolean hasOperator = op != null;
        System.out.println("[SHOW-RUN-CONDITION-CHECK] hasOperator:" + hasOperator + " (ignores waiting-queue state)");
        return hasOperator;
    }
}