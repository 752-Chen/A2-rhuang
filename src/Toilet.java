/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * A toilet is a park facility, not an attraction. It still implements the
 * Inspectable contract so staff can run a sanitary inspection through the same
 * shared interface used for rides.
 */
public class Toilet implements Inspectable{
    /** Unique identifier of the toilet facility */
    private final String facilityId;
    /** True while the toilet is closed during inspection */
    private boolean underInspectionFlag;
    /** Text recording the outcome of the most recent sanitary inspection */
    private String inspectionResultMsg;

    /**
     * Constructs a Toilet with its ID and an initial no-inspection state.
     *
     * @param facilityId unique facility ID
     */
    public Toilet(String facilityId) {
        this.facilityId = facilityId;
        underInspectionFlag = false;
        inspectionResultMsg = "No inspection performed yet.";
    }

    /**
     * Runs the sanitary inspection: closes the facility, records the result,
     * then reopens it.
     */
    @Override
    public void inspect(){
        close();
        System.out.println("[TOILET-INSPECTION] Sanitary inspection for facility id:" + facilityId);
        inspectionResultMsg = " Toilet sanitary inspection passed";
        System.out.println("[TOILET-INSPECTION-RESULT] " + inspectionResultMsg);
        open();
    }

    /** 
     * Closes the toilet so it cannot be used during the inspection. 
    */
    @Override
    public void close(){
        underInspectionFlag = true;
        System.out.println("[TOILET-CLOSED] Facility closed during inspection");
    }

    /** 
     * Reopens the toilet after the inspection has finished. 
    */
    @Override
    public void open(){
        underInspectionFlag = false;
        System.out.println("[TOILET-OPENED] Inspection complete, facility open again");
    }

    /** 
     * @return true if the toilet is currently closed under inspection 
    */
    @Override
    public boolean isUnderInspection(){
        return underInspectionFlag;
    }

    /** 
     * @return the recorded inspection result message 
    */
    @Override
    public String getInspectionResult(){
        return inspectionResultMsg;
    }

    /** 
     * @return the toilet's unique facility ID 
    */
    public String getFacilityId() { return facilityId; }

    /**
     * Returns a readable one-line summary of the toilet for console output.
     *
     * @return a string containing the facility ID and inspection status
     */
    @Override
    public String toString() {
        return "Toilet{facilityId='" + facilityId + "', underInspection=" + underInspectionFlag + "}";
    }
}
