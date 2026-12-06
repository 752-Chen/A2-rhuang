import java.util.Set;

public class ParkDailyReport {
    private String reportDateText;

    public ParkDailyReport(String reportDateText) {
        this.reportDateText = reportDateText;
    }

    public void printDailySummary(int totalAttractionCount, Set<Visitor> distinctVisitors) {
        System.out.println("\n PARK DAILY OPERATIONAL REPORT | " + reportDateText + " ");
        System.out.println("Total attractions registered in park: " + totalAttractionCount);
        System.out.println("Total distinct unique visitors for today: " + distinctVisitors.size());
        System.out.println(" ");
    }

    public String getReportDateText() { 
        return reportDateText; 
    }
}
