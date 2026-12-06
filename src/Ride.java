/**
 * 
 */
public class Ride extends Attraction implements Inspectable{
    private boolean isInspectingNow;
    private String inspectionResultText;

    public Ride(String attractionId, String attractionName, int maxPerCycle, int minAge, int minHeightCm) {
        super(attractionId, attractionName, maxPerCycle, minAge, minHeightCm);
        isInspectingNow = false;
        inspectionResultText = "No inspection executed yet.";
    }

    @Override 
    public void inspect(){
        close();
        System.out.println("[RIDE-SAFETY-INSPECTION] Performing technical safety inspection on ride " + getAttractionName());
        inspectionResultText = " Ride safety inspection passed.";
        System.out.println("[RIDE-INSPECTION-OUTCOME] " + inspectionResultText);
        open();
    }

    @Override
    public void close() {
        isInspectingNow = true;
        System.out.println("[RIDE-STATUS-CLOSED] Ride closed during inspection");
    }

    @Override
    public void open() {
        isInspectingNow = false;
        System.out.println("[RIDE-STATUS-OPEN] Inspection done, ride reopen for visitors");
    }

    @Override 
    public boolean isUnderInspection() {
        return isInspectingNow;
    }

    @Override 
    public String getInspectionResult() {
        return inspectionResultText;
    }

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