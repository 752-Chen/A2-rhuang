/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Part 2 subclass: Ride. Extends Attraction and implements Inspectable.
 * Run rule: a ride may run a cycle only if it has an operator, its queue is
 * not empty, and it is not currently closed for inspection.
 */
public class Ride extends Attraction implements Inspectable {
    // True while the ride is closed during a safety inspection 
    private boolean isInspectingNow;
    // Text recording the outcome of the most recent inspection
    private String inspectionResultText;

    /**
     * Constructs a Ride with its attraction details and inspection state.
     *
     * @param attractionId unique ride ID
     * @param attractionName display name of the ride
     * @param maxPerCycle maximum visitors served per cycle
     * @param minAge minimum allowed visitor age
     * @param minHeightCm minimum allowed visitor height in centimetres
     */
    public Ride(String attractionId, String attractionName, int maxPerCycle, int minAge, int minHeightCm) {
        super(attractionId, attractionName, maxPerCycle, minAge, minHeightCm);
        isInspectingNow = false;
        inspectionResultText = "No inspection executed yet.";
    }

    /**
     * Runs the safety inspection: closes the ride, records the passed result,
     * then reopens it. Inspection is performed through the Inspectable contract.
     */
    @Override
    public void inspect() {
        close();
        System.out.println("[RIDE-SAFETY-INSPECTION] Performing technical safety inspection on ride " + getAttractionName());
        inspectionResultText = " Ride safety inspection passed.";
        System.out.println("[RIDE-INSPECTION-OUTCOME] " + inspectionResultText);
        open();
    }

    /**
     *  Closes the ride so visitors cannot use it during the inspection. 
    */
    @Override
    public void close() {
        isInspectingNow = true;
        System.out.println("[RIDE-STATUS-CLOSED] Ride closed during inspection");
    }

    /** 
     * Reopens the ride after the inspection has finished. 
    */
    @Override
    public void open() {
        isInspectingNow = false;
        System.out.println("[RIDE-STATUS-OPEN] Inspection done, ride reopen for visitors");
    }

    /** 
     * @return true if the ride is currently closed under inspection 
    */
    @Override
    public boolean isUnderInspection() {
        return isInspectingNow;
    }

    /** 
     * @return the recorded inspection result text 
    */
    @Override
    public String getInspectionResult() {
        return inspectionResultText;
    }

    /**
     * Ride-specific cycle condition: operator present, queue not empty and
     * the ride is not under inspection. Each condition is logged for visibility.
     *
     * @return true if the ride satisfies all three conditions
     */
    @Override
    public boolean canRunCycle() {
        Staff op = getAssignedOperator();
        boolean hasStaff = op != null;
        boolean queueNotEmpty = !getWaitingQueue().isEmpty();
        boolean notInspecting = !isUnderInspection();
        System.out.println("[RIDE-RUN-CONDITION-CHECK] hasOperator:" + hasStaff + " | queueNotEmpty:" + queueNotEmpty + " | notInspecting:" + notInspecting);
        return hasStaff && queueNotEmpty && notInspecting;
    }
}
