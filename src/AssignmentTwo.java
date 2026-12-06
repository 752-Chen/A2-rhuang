import java.util.*;

public class AssignmentTwo{
    public static void main(String[] args) throws InterruptedException {
        Scanner scannerAdmin = new Scanner(System.in);
        System.out.println(" THEME PARK SIMULATION SYSTEM (ADMIN MODE) \n");

        Staff staffAlice = new Staff(101, "Alice Ride Operator", 28, "Ride Technician");
        Staff staffBob = new Staff(102, "Show Manager Bob", 35, "Show-Director");

        Visitor vAmy = new Visitor(201, "Amy", 11, "Brisbane");
        Visitor vBen = new Visitor(202, "Ben", 42, "GoldCoast");
        Visitor vChloe = new Visitor(203, "Chloe", 20, "Sydney");

        Ride rollerCoasterRide = new Ride("R001", "BigRollerCoaster", 3, 10, 110);
        Show musicalShow = new Show("S001", "Evening-Musical-Show", 4, 5, 80);
        Toilet publicRestRoom = new Toilet("T001");

        Park themePark = new Park();
        themePark.registerAttraction(rollerCoasterRide);
        themePark.registerAttraction(musicalShow);

        Ticket dayTicket = new Ticket(5001, "Day-Pass-Adult", 79.99);
        FoodTruck snackTruck = new FoodTruck("FT01", "Burger-Snack-Truck");
        snackTruck.addMenuItem("CheeseBurger");
        snackTruck.addMenuItem("Potato-Fries");
        GiftShop souvenirShop = new GiftShop("GS01", "Park-Souvenir-Shop");
        souvenirShop.addGiftProduct("Park-Keychain");
        souvenirShop.addGiftProduct("Plush-Toy");
        ParkDailyReport dailyReport = new ParkDailyReport("2026-12-06");

        boolean running = true;
        while (running) {
            System.out.println("\n ADMIN MENU ");
            System.out.println("1. Part1: Display Staff & Visitor, sort visitors by age");
            System.out.println("2. Part2: Assign operators & inspect facilities (Ride, Toilet)");
            System.out.println("3. Part3: Queue operations + age & height validation");
            System.out.println("4. Part4: Ride history with two sorting methods");
            System.out.println("5. Part5: Run one attraction cycle");
            System.out.println("6. Part6: Park management, visitor statistics");
            System.out.println("7. Part7: Save / load park backup file");
            System.out.println("8. Part8: Run attractions with multi-threading");
            System.out.println("9. Extra features: Ticket, Food Truck, Gift Shop, Daily Report");
            System.out.println("0. Exit admin system");
            System.out.print("Enter your choice: ");

            if (!scannerAdmin.hasNextInt()) {
                scannerAdmin.next();
                System.out.println("Invalid input, please enter a number!");
                continue;
            }
            int option = scannerAdmin.nextInt();

            switch (option) {
                case 1:
                    System.out.println("\n PART 1 DEMO ");
                    System.out.println(" Staff instances ");
                    System.out.println(staffAlice);
                    System.out.println(staffBob);
                    System.out.println("\n Visitor instances before sorting ");
                    System.out.println(vAmy);
                    System.out.println(vBen);
                    System.out.println(vChloe);
                    List<Visitor> visitorListPart1 = new ArrayList<>(List.of(vAmy, vBen, vChloe));
                    Collections.sort(visitorListPart1);
                    System.out.println("\nVisitors SORT BY AGE:");
                    visitorListPart1.forEach(System.out::println);
                    break;

                case 2:
                    System.out.println("\n PART 2 DEMO ");
                    rollerCoasterRide.assignOperator(staffAlice);
                    musicalShow.assignOperator(staffBob);
                    staffAlice.performInspect(rollerCoasterRide);
                    staffBob.performInspect(publicRestRoom);
                    break;

                case 3:
                    System.out.println("\n PART3 DEMO ");
                    rollerCoasterRide.addVisitorToQueue(vAmy);
                    rollerCoasterRide.addVisitorToQueue(vBen);
                    rollerCoasterRide.addVisitorToQueue(vChloe);
                    rollerCoasterRide.printWaitingQueue();
                    rollerCoasterRide.removeNextWaitingVisitor();
                    rollerCoasterRide.printWaitingQueue();
                    break;

                case 4:
                    System.out.println("\n PART4 DEMO ");
                    rollerCoasterRide.addVisitorToHistory(vAmy);
                    rollerCoasterRide.addVisitorToHistory(vBen);
                    rollerCoasterRide.addVisitorToHistory(vChloe);
                    System.out.println("Is visitor vAmy present inside history? " + rollerCoasterRide.visitorIsInHistory(vAmy));
                    System.out.println("Total history-record count: " + rollerCoasterRide.getHistoryRecordCount());
                    rollerCoasterRide.printHistoryOriginalOrder();
                    rollerCoasterRide.printHistorySortedByAge();
                    rollerCoasterRide.printHistorySortedByNameThenId();
                    break;

                case 5:
                    System.out.println("\n PART5 DEMO ");
                    musicalShow.assignOperator(staffBob);
                    rollerCoasterRide.addVisitorToQueue(vAmy);
                    rollerCoasterRide.addVisitorToQueue(vBen);
                    rollerCoasterRide.runOneCycle();
                    musicalShow.runOneCycle();
                    rollerCoasterRide.removeOperator();
                    rollerCoasterRide.runOneCycle();
                    rollerCoasterRide.assignOperator(staffAlice);
                    break;

                case 6:
                    System.out.println("\n PART6 DEMO ");
                    Attraction foundRide = themePark.getAttractionById("R001");
                    Map<String, Integer> seatCountMap = themePark.getEachAttractionServedSeatsCount();
                    System.out.println("Per-attraction served-seats: " + seatCountMap);
                    Set<Visitor> distinctVisitorsSet = themePark.getAllDistinctVisitorsParkWide();
                    System.out.println("Park-wide distinct visitor count = " + distinctVisitorsSet.size());
                    break;

                case 7:
                    System.out.println("\n PART7 DEMO ");
                    String backupFileName = "park_backup.txt";
                    boolean saveResult = themePark.saveParkToTextFile(backupFileName);
                    Park freshLoadedPark = new Park();
                    boolean loadSuccess = freshLoadedPark.loadParkFromTextFile(backupFileName);
                    System.out.println("Save-status:" + saveResult + " | Load-status:" + loadSuccess);
                    break;

                case 8:
                    System.out.println("\n PART8 DEMO ");
                    themePark.resetGlobalCounter();
                    List<Attraction> runConcurrentList = Arrays.asList(rollerCoasterRide, musicalShow);
                    themePark.runAttractionsConcurrent(runConcurrentList, 2);
                    System.out.println("FINAL PARK-WIDE GLOBAL-SERVED-TOTAL = " + themePark.getGlobalServedTotal());
                    break;

                case 9:
                    System.out.println("\n EXTRA FEATURES DEMO ");
                    System.out.println(dayTicket);
                    dayTicket.useTicket();
                    snackTruck.printWholeMenu();
                    souvenirShop.showAllProducts();
                    Set<Visitor> set = themePark.getAllDistinctVisitorsParkWide();
                    dailyReport.printDailySummary(themePark.getEachAttractionServedSeatsCount().size(), set);
                    break;

                case 0:
                    running = false;
                    System.out.println("Administrator logs out of the system.");
                    break;

                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        }
        scannerAdmin.close();
    }
}
