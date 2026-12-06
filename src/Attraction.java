import java.util.*;

/**
 * 
 * Attraction
 */
public abstract class Attraction {
    private final String attractionId;
    private final String attractionName;
    private Staff assignedOperator;
    private final int maxVisitorsPerCycle;
    private int totalCycleRanCount;

    private int minAge;
    private int minHeightCm;

    private final Queue<Visitor> waitingQueue;
    private final List<Visitor> servedHistory;

    public Attraction(String attractionId, String attractionName, int maxVisitorsPerCycle, int minAge, int minHeightCm) {
        this.attractionId = attractionId;
        this.attractionName = attractionName;
        this.maxVisitorsPerCycle = maxVisitorsPerCycle;
        this.minAge = minAge;
        this.minHeightCm = minHeightCm;
        this.totalCycleRanCount = 0;
        this.waitingQueue = new LinkedList<>();
        this.servedHistory = new ArrayList<>();
    }

    public boolean checkVisitorEligible(Visitor visitor) {
        if (visitor.getAge() < minAge) {
            System.out.println("[AGE-REJECT] Visitor " + visitor.getName() + " age(" + visitor.getAge() + ") below minAge(" + minAge + ")");
            return false;
        }
        int simulatedVisitorHeight = visitor.getAge() * 6;
        if (simulatedVisitorHeight < minHeightCm) {
            System.out.println("[HEIGHT-REJECT] Visitor " + visitor.getName() + " height(" + simulatedVisitorHeight + "cm) below minHeight(" + minHeightCm + "cm)");
            return false;
        }
        return true;
    }

    public boolean addVisitorToQueue(Visitor visitor) {
        if (visitor == null) {
            System.out.println("[QUEUE-ERROR] Cannot add null visitor");
            return false;
        }
        if (!checkVisitorEligible(visitor)) {
            return false;
        }
        boolean success = waitingQueue.offer(visitor);
        if (success) {
            System.out.println("[QUEUE-ADD] Visitor added: " + visitor + " | queue size now=" + waitingQueue.size());
        } else {
            System.out.println("[QUEUE-FAIL] Add visitor failed");
        }
        return success;
    }

    public Visitor removeNextWaitingVisitor() {
        Visitor next = waitingQueue.poll();
        if (next != null) {
            System.out.println("[QUEUE-DEQUEUE] Next visitor taken: " + next);
        } else {
            System.out.println("[QUEUE-EMPTY] No visitors waiting");
        }
        return next;
    }

    public void printWaitingQueue() {
        System.out.println("\n Waiting Queue for " + attractionName);
        if (waitingQueue.isEmpty()) {
            System.out.println("Queue is EMPTY");
            return;
        }
        for (Visitor v : waitingQueue) {
            System.out.println(" > " + v);
        }
    }

    public Queue<Visitor> getWaitingQueue() { return waitingQueue; }

    public void addVisitorToHistory(Visitor visitor) {
        if (visitor == null) return;
        servedHistory.add(visitor);
        System.out.println("[HISTORY-RECORD] saved served visitor: " + visitor);
    }

    public boolean visitorIsInHistory(Visitor visitor) {
        return servedHistory.contains(visitor);
    }

    public int getHistoryRecordCount() {
        return servedHistory.size();
    }

    public void printHistoryOriginalOrder() {
        System.out.println("\n Served-History original order: " + attractionName);
        if (servedHistory.isEmpty()) {
            System.out.println("No served-history records");
            return;
        }
        for (Visitor v : servedHistory) System.out.println("  " + v);
    }

    public void printHistorySortedByAge() {
        System.out.println("\n History sorted BY AGE for " + attractionName);
        List<Visitor> tempCopy = new ArrayList<>(servedHistory);
        Collections.sort(tempCopy);
        tempCopy.forEach(System.out::println);
    }

    public void printHistorySortedByNameThenId() {
        System.out.println("\n History sorted BY-NAME-THEN-ID for " + attractionName);
        List<Visitor> tempCopy = new ArrayList<>(servedHistory);
        tempCopy.sort(Comparator.comparing(Visitor::getName).thenComparingInt(Visitor::getVisitorId));
        tempCopy.forEach(System.out::println);
    }

    public List<Visitor> getServedHistory() { return servedHistory; }

    public abstract boolean canRunCycle();

    public void runOneCycle() {
        if (!canRunCycle()) {
            System.out.println("\n[CYCLE-REFUSED] Attraction " + attractionName + " cannot execute this cycle");
            return;
        }
        System.out.println("\n RUN ONE CYCLE for attraction [" + attractionName + "] ");
        int takeNumber = Math.min(maxVisitorsPerCycle, waitingQueue.size());
        for (int i = 0; i < takeNumber; i++) {
            Visitor v = removeNextWaitingVisitor();
            if (v != null) addVisitorToHistory(v);
        }
        totalCycleRanCount++;
        System.out.println("[CYCLE-COMPLETE] attraction " + attractionName + ", total cycles run today = " + totalCycleRanCount);
    }

    public void assignOperator(Staff op) {
        assignedOperator = op;
        if (op != null) {
            System.out.println("[OPERATOR-SET] Attraction " + attractionName + " operator assigned: " + op.getName());
        } else {
            System.out.println("[OPERATOR-CLEAR] Attraction " + attractionName + " operator removed");
        }
    }
    public void removeOperator() { 
        assignOperator(null); 
    }

    public Staff getAssignedOperator() { 
        return assignedOperator; 
    }

    public String getAttractionId() { 
        return attractionId; 
    }

    public String getAttractionName() { 
        return attractionName; 
    }

    public int getMaxVisitorsPerCycle() { 
        return maxVisitorsPerCycle; 
    }

    public int getTotalCycleRanCount() { 
        return totalCycleRanCount; 
    }

    public int getMinAge() { 
        return minAge; 
    }

    public int getMinHeightCm() { 
        return minHeightCm; 
    }

    @Override
    public String toString() {
        return "Attraction[" + attractionId + "] Name:'" + attractionName + "', maxPerCycle:" + maxVisitorsPerCycle + ", minAge:" + minAge + ", minHeightCm:" + minHeightCm + ", totalCycles:" + totalCycleRanCount + ", operator:" + assignedOperator;
    }
} 