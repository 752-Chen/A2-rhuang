/**
 * 
 * Toilet
 */
public class Toilet implements Inspectable{
    private final String facilityId;
    private boolean underInspectionFlag;
    private String inspectionResultMsg;

    public Toilet(String facilityId) {
        this.facilityId = facilityId;
        underInspectionFlag = false;
        inspectionResultMsg = "No inspection performed yet.";
    }

    @Override 
    public void inspect(){
        close();
        System.out.println("[TOILET-INSPECTION] Sanitary inspection for facility id:" + facilityId);
        inspectionResultMsg = " Toilet sanitary inspection passed";
        System.out.println("[TOILET-INSPECTION-RESULT] " + inspectionResultMsg);
        open();
    }

    @Override 
    public void close(){
        underInspectionFlag = true;
        System.out.println("[TOILET-CLOSED] Facility closed during inspection");
    }

    @Override
    public void open(){
        underInspectionFlag = false;
        System.out.println("[TOILET-OPENED] Inspection complete, facility open again");
    }

    @Override 
    public boolean isUnderInspection(){
        return underInspectionFlag;
    }

    @Override
    public String getInspectionResult(){
        return inspectionResultMsg;
    }

    public String getFacilityId() { return facilityId; }

    @Override
    public String toString() {
        return "Toilet{facilityId='" + facilityId + "', underInspection=" + underInspectionFlag + "}";
    }
}
