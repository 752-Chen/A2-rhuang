import java.io.*;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Manages the whole collection of attractions together: registering them,
 * looking one up by ID, counting served seats per attraction and counting
 * distinct visitors across the park. It also handles concurrent execution
 * of attractions, the park-wide served total, and backup save/restore to a
 * text file with graceful handling of missing or corrupted data.
 */
public class Park {
    // Maps each attraction's unique ID to its Attraction object for one-step lookup
    private final Map<String, Attraction> attractionHashMap;
    // Park-wide running total of visitors served across all attractions 
    private int parkWideGlobalServedTotal;

    // Creates an empty park with an empty attraction map and a zero global total. 
    public Park() {
        attractionHashMap = new HashMap<>();
        parkWideGlobalServedTotal = 0;
    }

    /**
     * Registers an attraction under its own ID.
     *
     * @param attr the attraction to register; ignored if null
     */
    public void registerAttraction(Attraction attr) {
        if (attr == null) return;
        attractionHashMap.put(attr.getAttractionId(), attr);
        System.out.println("[PARK-REGISTER-ATTR] Registered attraction ID:" + attr.getAttractionId() + " name:" + attr.getAttractionName());
    }

    /**
     * Runs the given attractions concurrently on a fixed thread pool and waits
     * for all of them to finish. Each cycle's served count is added to the shared
     * park-wide total inside a synchronized block, so concurrent updates stay safe.
     *
     * @param list the attractions to run concurrently
     * @param threadCount number of worker threads in the pool
     */
    public void runAttractionsConcurrent(List<Attraction> list, int threadCount) {
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        for(Attraction attr : list){
            executor.submit(() -> {
                System.out.println("[CONCURRENT-TASK] Start runOneCycle for: " + attr.getAttractionName());
                int servedThisRun = attr.runOneCycle();
                // Synchronize on the shared park-wide total before updating it
                synchronized (this){
                    addToGlobalServed(servedThisRun);
                }
            });
        }
        executor.shutdown();
        try {
            // Wait for all submitted tasks to finish before reporting the final total
            if(!executor.awaitTermination(10, TimeUnit.SECONDS)){
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
            System.err.println("[CONCURRENT-ERROR] Thread interrupted " + e.getMessage());
        }
        System.out.println("[CONCURRENT-FINISH] All attraction concurrent tasks finished.");
    }

    /**
     * Finds an attraction directly by its ID using the map.
     *
     * @param attractionId the ID to look up
     * @return the matching attraction, or null if no attraction has that ID
     */
    public Attraction getAttractionById(String attractionId) {
        Attraction found = attractionHashMap.get(attractionId);
        if (found != null) {
            System.out.println("[PARK-LOOKUP-SUCCESS] Found attraction id=" + attractionId);
        } else {
            System.out.println("[PARK-LOOKUP-FAILED] attraction id=" + attractionId + " NOT found");
        }
        return found;
    }

    /**
     * Counts served seats per attraction. A visitor served on multiple cycles
     * counts as multiple seats, so each attraction's history size is used.
     *
     * @return a map from attraction ID to its served-seat count
     */
    public Map<String, Integer> getEachAttractionServedSeatsCount() {
        Map<String, Integer> outputMap = new HashMap<>();
        for (Map.Entry<String, Attraction> entry : attractionHashMap.entrySet()) {
            Attraction a = entry.getValue();
            outputMap.put(a.getAttractionId(), a.getServedHistory().size());
        }
        return outputMap;
    }

    /**
     * Collects every served visitor into a Set. Because Visitor defines
     * equals/hashCode by visitorId, the same person attending more than once
     * is stored only once.
     *
     * @return the set of distinct park-wide visitors served today
     */
    public Set<Visitor> getAllDistinctVisitorsParkWide() {
        Set<Visitor> distinctVisitorSet = new HashSet<>();
        for (Attraction a : attractionHashMap.values()) {
            distinctVisitorSet.addAll(a.getServedHistory());
        }
        return distinctVisitorSet;
    }

    /**
     * Adds to the shared served total. Synchronized to protect concurrent updates.
     *
     * @param addAmount visitors served in the latest cycle
     */
    public synchronized void addToGlobalServed(int addAmount) {
        parkWideGlobalServedTotal += addAmount;
    }

    /** @return the current park-wide served total (thread-safe) */
    public synchronized int getGlobalServedTotal() {
        return parkWideGlobalServedTotal;
    }

    /** Resets the park-wide served total to zero before a new demonstration. */
    public synchronized void resetGlobalCounter() {
        parkWideGlobalServedTotal = 0;
    }

    /**
     * Saves the whole park state to a text file.
     * Format per attraction: Q lines for waiting visitors, H lines for served
     * history, one RIDE/SHOW line with operator and saved cycle count, then END_ATTR.
     * The try-with-resources block guarantees the PrintWriter is closed.
     *
     * @param filePath destination backup file path
     * @return true if the backup was written; false on an IO failure
     */
    public boolean saveParkToTextFile(String filePath) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            pw.println("PARK_BACKUP_FILE_V1");
            for (Attraction attr : attractionHashMap.values()) {

                // Save visitors still waiting in this attraction's queue
                for (Visitor v : attr.getWaitingQueue()) {
                    pw.printf("Q,%d,%s,%d,%d,%s%n", v.getVisitorId(), v.getName(), v.getAge(), v.getHeightCm(), v.getHomeTown());
                }
                // Save visitors already served by this attraction
                for (Visitor v : attr.getServedHistory()) {
                    pw.printf("H,%d,%s,%d,%d,%s%n", v.getVisitorId(), v.getName(), v.getAge(), v.getHeightCm(), v.getHomeTown());
                }
                // Operator is stored as id|name|age|role, or the literal "null"
                Staff op = attr.getAssignedOperator();
                String opText = (op == null) ? "null" : op.getStaffId() + "|" + op.getName() + "|" + op.getAge() + "|" + op.getRole();
                pw.printf("%s,%s,%s,%d,%d,%d,%s,%d%n",
                        (attr instanceof Ride ? "RIDE" : "SHOW"),
                        attr.getAttractionId(),
                        attr.getAttractionName(),
                        attr.getMaxVisitorsPerCycle(),
                        attr.getMinAge(),
                        attr.getMinHeightCm(),
                        opText,
                        attr.getTotalCycleRanCount()
                    );
                pw.println("END_ATTR");
            }
            System.out.println("[PARK-SAVE-OK] Park state saved into file: " + filePath);
            return true;
        } catch (IOException e) {
            System.err.println("[PARK-SAVE-IO-ERROR] " + e.getMessage());
            return false;
        }
    }

    /**
     * Restores park state from a previously saved text file.
     * The old in-memory park is cleared first. A missing file is reported and
     * returns false; an individual malformed line is skipped and counted rather
     * than crashing the whole load. Line-by-line failures are caught locally.
     *
     * @param filePath source backup file path
     * @return true if the load completed; false if the file is missing or unreadable
     */
    public boolean loadParkFromTextFile(String filePath) {
        attractionHashMap.clear();
        File targetFile = new File(filePath);
        if (!targetFile.exists()) {
            System.err.println("[PARK-LOAD-WARNING] Backup file does NOT exist!");
            return false;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(targetFile))) {
            String oneLine;
            Attraction currentLoadingAttr = null;
            // Counters used to report how many lines restored and how many were skipped
            int loadSuccessLines = 0;
            int loadFailLines = 0;
            while ((oneLine = br.readLine()) != null) {
                oneLine = oneLine.trim();
                if (oneLine.isBlank()) continue;
                String[] splitParts = oneLine.split(",");
                try {
                    if (oneLine.startsWith("PARK_BACKUP_FILE_V1")) continue;
                    if (oneLine.startsWith("END_ATTR")) { currentLoadingAttr = null; continue; }

                    if (splitParts[0].equals("RIDE") || splitParts[0].equals("SHOW")) {
                        // Rebuild the attraction, restore its cycle count and operator
                        String type = splitParts[0];
                        String aid = splitParts[1];
                        String aname = splitParts[2];
                        int maxCycle = Integer.parseInt(splitParts[3]);
                        int minAge = Integer.parseInt(splitParts[4]);
                        int minH = Integer.parseInt(splitParts[5]);
                        String opStr = splitParts[6];
                        int savedCycleCount = Integer.parseInt(splitParts[7]);

                        if (type.equals("RIDE")) {
                            currentLoadingAttr = new Ride(aid, aname, maxCycle, minAge, minH);
                        } else {
                            currentLoadingAttr = new Show(aid, aname, maxCycle, minAge, minH);
                        }
                        currentLoadingAttr.setTotalCycleRanCount(savedCycleCount);
                        if (!opStr.equals("null")) {
                            String[] opParts = opStr.split("\\|");
                            int sid = Integer.parseInt(opParts[0]);
                            String sname = opParts[1];
                            int sage = Integer.parseInt(opParts[2]);
                            String srole = opParts[3];
                            Staff tempStaff = new Staff(sid, sname, sage, srole);
                            currentLoadingAttr.assignOperator(tempStaff);
                        }
                        registerAttraction(currentLoadingAttr);
                        loadSuccessLines++;
                    } else if (splitParts[0].equals("Q") && currentLoadingAttr != null) {
                        // Restore a visitor waiting in the current attraction's queue
                        int vid = Integer.parseInt(splitParts[1]);
                        String vname = splitParts[2];
                        int vage = Integer.parseInt(splitParts[3]);
                        int vheightCm = Integer.parseInt(splitParts[4]);
                        String town = splitParts[5];
                        Visitor v = new Visitor(vid, vname, vage, vheightCm, town);
                        currentLoadingAttr.addVisitorToQueue(v);
                        loadSuccessLines++;
                    } else if (splitParts[0].equals("H") && currentLoadingAttr != null) {
                        // Restore a visitor recorded in the current attraction's history
                        int vid = Integer.parseInt(splitParts[1]);
                        String vname = splitParts[2];
                        int vage = Integer.parseInt(splitParts[3]);
                        int vheightCm = Integer.parseInt(splitParts[4]);
                        String town = splitParts[5];
                        Visitor v = new Visitor(vid, vname, vage, vheightCm, town);
                        currentLoadingAttr.addVisitorToHistory(v);
                        loadSuccessLines++;
                    }
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                    // Skip only this corrupted line; the rest of the backup keeps loading
                    loadFailLines++;
                    System.err.println("[PARK-LOAD-SKIP-BAD-LINE] skip corrupted line >> " + oneLine + " | error:" + ex.getMessage());
                }
            }
            // Final summary: report skipped corrupted lines when any occurred
            if(loadFailLines > 0){
                System.out.printf("[PARK-LOAD-FINISHED] load done, success lines:%d, skipped corrupted lines:%d%n", loadSuccessLines, loadFailLines);
            }else{
                System.out.println("[PARK-LOAD-SUCCESS] Complete loading backup file");
            }
            return true;
        } catch (IOException e) {
            System.err.println("[PARK-LOAD-FATAL-IO-ERROR] " + e.getMessage());
            return false;
        }
    }

}
