import java.util.*;

/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Abstract base class holding all state and behaviour shared by every kind of
 * attraction (currently Ride and Show): identity, operator, capacity per
 * cycle, eligibility limits, the waiting queue and the served-history list.
 *
 * The rule for whether a cycle may run differs between subclasses, so that
 * decision is left to the abstract method canRunCycle(), while the common
 * cycle machinery lives once in runOneCycle().
 */
public abstract class Attraction {
    /** 
     * Unique identifier used by the Park map to look up this attraction 
    */
    private final String attractionId;
    /** 
     * Attraction's display name 
    */
    private final String attractionName;
    /** 
     * Staff member currently assigned as the operator, or null if none 
    */
    private Staff assignedOperator;
    /** 
     * Maximum number of visitors served in one cycle 
    */
    private final int maxVisitorsPerCycle;
    /** 
     * Number of cycles this attraction has run during the day 
    */
    private int totalCycleRanCount;

    /** 
     * Minimum visitor age allowed on this attraction 
    */
    private final int minAge;
    /** 
     * Minimum visitor height (cm) allowed on this attraction 
    */
    private final int minHeightCm;

    // FIFO waiting line: visitors are served in the order they joined 
    private final Queue<Visitor> waitingQueue;
    // Served records: the same visitor may appear more than once after repeat visits 
    private final List<Visitor> servedHistory;

    /**
     * Constructs an Attraction with its fixed identity, limits and empty
     * queue and history collections.
     *
     * @param attractionId unique attraction ID
     * @param attractionName display name of the attraction
     * @param maxVisitorsPerCycle maximum visitors served per cycle
     * @param minAge minimum allowed visitor age
     * @param minHeightCm minimum allowed visitor height in centimetres
     */
    public Attraction(String attractionId, String attractionName, int maxVisitorsPerCycle, int minAge, int minHeightCm) {
        this.attractionId = attractionId;
        this.attractionName = attractionName;
        this.maxVisitorsPerCycle = maxVisitorsPerCycle;
        this.minAge = minAge;
        this.minHeightCm = minHeightCm;

        this.totalCycleRanCount = 0;
        // Queue preserves arrival order (FIFO); List grows without a fixed size
        this.waitingQueue = new LinkedList<>();
        this.servedHistory = new ArrayList<>();
    }

    /**
     * Checks whether a visitor meets this attraction's age and height limits.
     *
     * @param visitor the visitor to validate
     * @return true if the visitor is eligible; false otherwise
     */
    public boolean checkVisitorEligible(Visitor visitor) {
        if (visitor == null) {
            System.out.println("[ELIGIBILITY-ERROR] Visitor cannot be null");
            return false;
        }
        if (visitor.getAge() < minAge) {
            System.out.println("[AGE-REJECT] Visitor "
                    + visitor.getName()
                    + " age(" + visitor.getAge()
                    + ") below minAge(" + minAge + ")");
            return false;
        }

        if (visitor.getHeightCm() < minHeightCm) {
            System.out.println("[HEIGHT-REJECT] Visitor "
                    + visitor.getName()
                    + " height(" + visitor.getHeightCm()
                    + "cm) below minHeight("
                    + minHeightCm + "cm)");
            return false;
        }
        return true;
    }

    /**
     * Validates a visitor and, if eligible, adds them to the waiting queue.
     *
     * @param visitor the visitor who wants to join the line
     * @return true if the visitor was added successfully; false if rejected
     */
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

    /**
     * Removes and returns the visitor at the front of the waiting queue.
     *
     * @return the next waiting visitor, or null if the queue is empty
     */
    public Visitor removeNextWaitingVisitor() {
        Visitor next = waitingQueue.poll();
        if (next != null) {
            System.out.println("[QUEUE-DEQUEUE] Next visitor taken: " + next);
        } else {
            System.out.println("[QUEUE-EMPTY] No visitors waiting");
        }
        return next;
    }

    /** 
     * Prints all waiting visitors in queue order. 
    */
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

    /** 
     * @return the waiting queue (exposed for backup saving and statistics) 
    */
    public Queue<Visitor> getWaitingQueue() { return waitingQueue; }

    /**
     * Records a visitor in the served history after a successful cycle.
     *
     * @param visitor the visitor who has been served
     */
    public void addVisitorToHistory(Visitor visitor) {
        if (visitor == null) return;
        servedHistory.add(visitor);
        System.out.println("[HISTORY-RECORD] saved served visitor: " + visitor);
    }

    /**
     * Checks whether a visitor already appears in the served history.
     * Uses equals() based on visitorId supplied by the Visitor class.
     *
     * @param visitor the visitor to look for
     * @return true if the visitor is already recorded
     */
    public boolean visitorIsInHistory(Visitor visitor) {
        return servedHistory.contains(visitor);
    }

    /** 
     * @return the number of visitors recorded in the history 
    */
    public int getHistoryRecordCount() {
        return servedHistory.size();
    }

    /** 
     * Prints the served history in its original (service) order. 
    */
    public void printHistoryOriginalOrder() {
        System.out.println("\n Served-History original order: " + attractionName);
        if (servedHistory.isEmpty()) {
            System.out.println("No served-history records");
            return;
        }
        for (Visitor v : servedHistory) System.out.println("  " + v);
    }

    /**
     * Prints a copy of the history sorted by visitor age, using the
     * Comparable ordering implemented in Visitor. The stored list itself
     * is not reordered.
     */
    public void printHistorySortedByAge() {
        System.out.println("\n History sorted BY AGE for " + attractionName);
        List<Visitor> tempCopy = new ArrayList<>(servedHistory);
        Collections.sort(tempCopy);
        tempCopy.forEach(System.out::println);
    }

    /**
     * Prints a copy of the history sorted by visitor name, then by visitor ID
     * for visitors with the same name. A Comparator is used because this
     * second ordering is independent of the age-based Comparable ordering.
     */
    public void printHistorySortedByNameThenId() {
        System.out.println("\n History sorted BY-NAME-THEN-ID for " + attractionName);
        List<Visitor> tempCopy = new ArrayList<>(servedHistory);
        tempCopy.sort(Comparator.comparing(Visitor::getName).thenComparingInt(Visitor::getVisitorId));
        tempCopy.forEach(System.out::println);
    }

    /** 
     * @return the served-history list (exposed for statistics and backup saving) 
    */
    public List<Visitor> getServedHistory() { return servedHistory; }

    /**
     * Subclass-supplied rule deciding whether a cycle may run now.
     * Ride and Show implement this rule differently.
     *
     * @return true if the attraction is allowed to run a cycle
     */
    public abstract boolean canRunCycle();

    /**
     * Runs one shared cycle: checks the subclass condition, takes up to
     * maxVisitorsPerCycle visitors from the front of the queue, records them
     * in the history, and increments the cycle counter.
     *
     * @return the number of visitors served during this cycle (0 if refused)
     */
    public int runOneCycle() {
        if (!canRunCycle()) {
            System.out.println("\n[CYCLE-REFUSED] Attraction " + attractionName + " cannot execute this cycle");
            return 0;
        }
        System.out.println("\n RUN ONE CYCLE for attraction [" + attractionName + "] ");
        // Serve at most the attraction's capacity, but never more than the queue holds
        int takeNumber = Math.min(maxVisitorsPerCycle, waitingQueue.size());
        int servedThisCycle = 0;
        for(int i=0; i < takeNumber; i++) {
            Visitor v = removeNextWaitingVisitor();
            if(v != null) {
                addVisitorToHistory(v);
                servedThisCycle++;
            }
        }
        totalCycleRanCount++;
        System.out.println("[CYCLE-COMPLETE] attraction " + attractionName + ", total cycles run today = " + totalCycleRanCount + " | served this cycle:" + servedThisCycle);
        return servedThisCycle;
    }

    /**
     * Assigns or removes the operator of this attraction.
     *
     * @param op the staff member to assign, or null to clear the operator
     */
    public void assignOperator(Staff op) {
        assignedOperator = op;
        if (op != null) {
            System.out.println("[OPERATOR-SET] Attraction " + attractionName + " operator assigned: " + op.getName());
        } else {
            System.out.println("[OPERATOR-CLEAR] Attraction " + attractionName + " operator removed");
        }
    }

    // Removes the current operator by delegating to assignOperator(null).
    public void removeOperator() {
        assignOperator(null);
    }

    // @return the currently assigned operator, or null if there is none
    public Staff getAssignedOperator() {
        return assignedOperator;
    }

    // @return the attraction's unique ID 
    public String getAttractionId() {
        return attractionId;
    }

    // @return the attraction's display name 
    public String getAttractionName() {
        return attractionName;
    }

    // @return the maximum visitors served per cycle
    public int getMaxVisitorsPerCycle() {
        return maxVisitorsPerCycle;
    }

    // @return the number of cycles run today
    public int getTotalCycleRanCount() {
        return totalCycleRanCount;
    }

    // @return the minimum allowed visitor age 
    public int getMinAge() {
        return minAge;
    }

    // @return the minimum allowed visitor height in centimetres
    public int getMinHeightCm() {
        return minHeightCm;
    }

    /**
     * Restores the saved cycle counter when loading the park from backup,
     * instead of replaying cycles (which would create extra queue/history records).
     *
     * @param totalCycleRanCount the previously saved cycle count
     */
    public void setTotalCycleRanCount(int totalCycleRanCount) {
        this.totalCycleRanCount = totalCycleRanCount;
    }

    /**
     * Returns a readable one-line summary of the attraction for console output.
     *
     * @return a string containing the attraction's key details
     */
    @Override
    public String toString() {
        return "Attraction[" + attractionId + "] Name:'" + attractionName + "', maxPerCycle:" + maxVisitorsPerCycle + ", minAge:" + minAge + ", minHeightCm:" + minHeightCm + ", totalCycles:" + totalCycleRanCount + ", operator:" + assignedOperator;
    }
}
