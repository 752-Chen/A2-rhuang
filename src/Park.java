import java.io.*;
import java.util.*;
/**
 *
 * Park
 */
public class Park {
    private final Map<String, Attraction> attractionHashMap;
    private int parkWideGlobalServedTotal;

    public Park() {
        attractionHashMap = new HashMap<>();
        parkWideGlobalServedTotal = 0;
    }

    public void registerAttraction(Attraction attr) {
        if (attr == null) return;
        attractionHashMap.put(attr.getAttractionId(), attr);
        System.out.println("[PARK-REGISTER-ATTR] Registered attraction ID:" + attr.getAttractionId() + " name:" + attr.getAttractionName());
    }

    public void runAttractionsConcurrent(List<Attraction> list, int threadCount) {
}

    public Attraction getAttractionById(String attractionId) {
        Attraction found = attractionHashMap.get(attractionId);
        if (found != null) {
            System.out.println("[PARK-LOOKUP-SUCCESS] Found attraction id=" + attractionId);
        } else {
            System.out.println("[PARK-LOOKUP-FAILED] attraction id=" + attractionId + " NOT found");
        }
        return found;
    }

    public Map<String, Integer> getEachAttractionServedSeatsCount() {
        Map<String, Integer> outputMap = new HashMap<>();
        for (Map.Entry<String, Attraction> entry : attractionHashMap.entrySet()) {
            Attraction a = entry.getValue();
            outputMap.put(a.getAttractionId(), a.getServedHistory().size());
        }
        return outputMap;
    }

    public Set<Visitor> getAllDistinctVisitorsParkWide() {
        Set<Visitor> distinctVisitorSet = new HashSet<>();
        for (Attraction a : attractionHashMap.values()) {
            distinctVisitorSet.addAll(a.getServedHistory());
        }
        return distinctVisitorSet;
    }

    public synchronized void addToGlobalServed(int addAmount) {
        parkWideGlobalServedTotal += addAmount;
    }
    public synchronized int getGlobalServedTotal() {
        return parkWideGlobalServedTotal;
    }
    public synchronized void resetGlobalCounter() {
        parkWideGlobalServedTotal = 0;
    }

    public boolean saveParkToTextFile(String filePath) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {
            pw.println("PARK_BACKUP_FILE_V1");
            for (Attraction attr : attractionHashMap.values()) {
                Staff op = attr.getAssignedOperator();
                String opText = (op == null) ? "null" : op.getStaffId() + "|" + op.getName();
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
                for (Visitor v : attr.getWaitingQueue()) {
                    pw.printf("Q,%d,%s,%d,%s%n", v.getVisitorId(), v.getName(), v.getAge(), v.getHomeTown());
                }
                for (Visitor v : attr.getServedHistory()) {
                    pw.printf("H,%d,%s,%d,%s%n", v.getVisitorId(), v.getName(), v.getAge(), v.getHomeTown());
                }
                pw.println("END_ATTR");
            }
            System.out.println("[PARK-SAVE-OK] Park state saved into file: " + filePath);
            return true;
        } catch (IOException e) {
            System.err.println("[PARK-SAVE-IO-ERROR] " + e.getMessage());
            return false;
        }
    }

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
            while ((oneLine = br.readLine()) != null) {
                oneLine = oneLine.trim();
                if (oneLine.isBlank()) continue;
                String[] splitParts = oneLine.split(",");
                try {
                    if (oneLine.startsWith("PARK_BACKUP_FILE_V1")) continue;
                    if (oneLine.startsWith("END_ATTR")) { currentLoadingAttr = null; continue; }

                    if (splitParts[0].equals("RIDE") || splitParts[0].equals("SHOW")) {
                        String type = splitParts[0];
                        String aid = splitParts[1];
                        String aname = splitParts[2];
                        int maxCycle = Integer.parseInt(splitParts[3]);
                        int minAge = Integer.parseInt(splitParts[4]);
                        int minH = Integer.parseInt(splitParts[5]);
                        String opStr = splitParts[6];

                        if (type.equals("RIDE")) {
                            currentLoadingAttr = new Ride(aid, aname, maxCycle, minAge, minH);
                        } else {
                            currentLoadingAttr = new Show(aid, aname, maxCycle, minAge, minH);
                        }
                        if (!opStr.equals("null")) {
                            String[] opParts = opStr.split("\\|");
                            int sid = Integer.parseInt(opParts[0]);
                            String sname = opParts[1];
                            Staff tempStaff = new Staff(sid, sname, 30, "loaded-operator");
                            currentLoadingAttr.assignOperator(tempStaff);
                        }
                        registerAttraction(currentLoadingAttr);
                    } else if (splitParts[0].equals("Q") && currentLoadingAttr != null) {
                        int vid = Integer.parseInt(splitParts[1]);
                        String vname = splitParts[2];
                        int vage = Integer.parseInt(splitParts[3]);
                        String town = splitParts[4];
                        Visitor v = new Visitor(vid, vname, vage, town);
                        currentLoadingAttr.addVisitorToQueue(v);
                    } else if (splitParts[0].equals("H") && currentLoadingAttr != null) {
                        int vid = Integer.parseInt(splitParts[1]);
                        String vname = splitParts[2];
                        int vage = Integer.parseInt(splitParts[3]);
                        String town = splitParts[4];
                        Visitor v = new Visitor(vid, vname, vage, town);
                        currentLoadingAttr.addVisitorToHistory(v);
                    }
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                    System.err.println("[PARK-LOAD-SKIP-BAD-LINE] skip corrupted line >> " + oneLine + " | error:" + ex.getMessage());
                }
            }
            System.out.println("[PARK-LOAD-SUCCESS] Complete loading backup file");
            return true;
        } catch (IOException e) {
            System.err.println("[PARK-LOAD-FATAL-IO-ERROR] " + e.getMessage());
            return false;
        }
    }

}
