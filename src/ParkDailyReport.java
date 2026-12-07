import java.util.Set;

/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Extra feature class: produces a simple daily operational report showing
 * how many attractions are registered and how many distinct visitors attended.
 */
public class ParkDailyReport {
    // Date text shown on the report, e.g. 2026-12-06
    private String reportDateText;

    /**
     * Constructs a report for the given date.
     *
     * @param reportDateText report date as a display string
     */
    public ParkDailyReport(String reportDateText) {
        this.reportDateText = reportDateText;
    }

    /**
     * Prints the daily summary: attraction count and distinct visitor count.
     * The distinct visitor set already removes duplicates via Visitor's equals/hashCode.
     *
     * @param totalAttractionCount number of attractions registered in the park
     * @param distinctVisitors set of distinct visitors served during the day
     */
    public void printDailySummary(int totalAttractionCount, Set<Visitor> distinctVisitors) {
        System.out.println("\n PARK DAILY OPERATIONAL REPORT | " + reportDateText + " ");
        System.out.println("Total attractions registered in park: " + totalAttractionCount);
        System.out.println("Total distinct unique visitors for today: " + distinctVisitors.size());
        System.out.println(" ");
    }

    // @return the report date text 
    public String getReportDateText() {
        return reportDateText;
    }
}
