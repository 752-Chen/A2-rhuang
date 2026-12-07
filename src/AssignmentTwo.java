import java.util.*;

/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Main demonstration class. The main method runs two phases:
 * 1. An automated scripted demo that exercises Parts 1 to 8 in order, plus the
 *    extra feature classes (Ticket, FoodTruck, GiftShop, ParkDailyReport).
 * 2. An interactive admin menu that repeats each demonstration on demand.
 * The main method is split into the eight logical parts required by the brief.
 */
public class AssignmentTwo{
    /**
     * Program entry point.
     *
     * @param args command-line arguments (not used)
     * @throws InterruptedException if a concurrent wait is interrupted
     */
    public static void main(String[] args) throws InterruptedException {
        System.out.println(" AUTOMATED SCRIPT DEMO (REQUIRED PARTS 1-8) \n");

        // PART 1 Modelling the park's people
        System.out.println(" PART 1 DEMO: Staff & Visitor, order visitors by age ");
        Staff staffAlice = new Staff(101, "Alice Ride Operator", 28, "Ride Technician");
        Staff staffBob = new Staff(102, "Show Manager Bob", 35, "Show-Director");

        Visitor vAmy = new Visitor(201, "Amy", 11, 145, "Brisbane");
        Visitor vBen = new Visitor(202, "Ben", 42, 170, "GoldCoast");
        Visitor vChloe = new Visitor(203, "Chloe", 20, 165, "Sydney");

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

        // PART 2 Attraction family & Inspectable
        System.out.println("\n######## PART 2 DEMO: Attraction abstract class, Inspectable interface ########");
        Ride rollerCoasterRide = new Ride("R001", "BigRollerCoaster", 3, 10, 110);
        Show musicalShow = new Show("S001", "Evening‑Musical‑Show", 4, 5, 80);
        Toilet publicRestRoom = new Toilet("T001");

        rollerCoasterRide.assignOperator(staffAlice);
        musicalShow.assignOperator(staffBob);
        musicalShow.removeOperator();
        musicalShow.assignOperator(staffBob);

        staffAlice.performInspect(rollerCoasterRide);
        staffBob.performInspect(publicRestRoom);

        //PART3 Waiting‑Queue
        System.out.println("\n PART3 DEMO: Waiting-Queue operations + age-height validation ");
        rollerCoasterRide.addVisitorToQueue(vAmy);
        rollerCoasterRide.addVisitorToQueue(vBen);
        rollerCoasterRide.addVisitorToQueue(vChloe);
        rollerCoasterRide.printWaitingQueue();
        rollerCoasterRide.removeNextWaitingVisitor();
        rollerCoasterRide.printWaitingQueue();

        // PART4 Served‑History two sort orders
        System.out.println("\n PART4 DEMO Served-History two sort orders ");
        rollerCoasterRide.addVisitorToHistory(vAmy);
        rollerCoasterRide.addVisitorToHistory(vBen);
        rollerCoasterRide.addVisitorToHistory(vChloe);
        System.out.println("Is visitor vAmy present inside history? " + rollerCoasterRide.visitorIsInHistory(vAmy));
        System.out.println("Total history-record count: " + rollerCoasterRide.getHistoryRecordCount());
        rollerCoasterRide.printHistoryOriginalOrder();
        rollerCoasterRide.printHistorySortedByAge();
        rollerCoasterRide.printHistorySortedByNameThenId();

        // PART5 Run attraction cycles
        System.out.println("\n PART5 DEMO run-cycle logic, accept / refuse run ");
        musicalShow.assignOperator(staffBob);
        rollerCoasterRide.addVisitorToQueue(vAmy);
        rollerCoasterRide.addVisitorToQueue(vBen);
        rollerCoasterRide.runOneCycle();
        musicalShow.runOneCycle();
        rollerCoasterRide.removeOperator();
        rollerCoasterRide.runOneCycle();
        rollerCoasterRide.assignOperator(staffAlice);

        // PART6 Whole‑park management 
        System.out.println("\n PART6 DEMO Park management class ");
        Park themeParkAuto = new Park();
        themeParkAuto.registerAttraction(rollerCoasterRide);
        themeParkAuto.registerAttraction(musicalShow);

        Attraction foundRideAuto = themeParkAuto.getAttractionById("R001");
        Attraction notExistAttrAuto = themeParkAuto.getAttractionById("R999");

        Map<String, Integer> seatCountMapAuto = themeParkAuto.getEachAttractionServedSeatsCount();
        System.out.println("Per-attraction served-seats (count multiple visits): " + seatCountMapAuto);
        Set<Visitor> distinctVisitorsSetAuto = themeParkAuto.getAllDistinctVisitorsParkWide();
        System.out.println("Park-wide DISTINCT-unique-visitor count = " + distinctVisitorsSetAuto.size());

        // PART7 Save‑Backup & Restore IO
        System.out.println("\n PART7 DEMO save-restore park persistent storage ");
        String backupFileNameAuto = "park_backup_auto.txt";
        boolean saveResultAuto = themeParkAuto.saveParkToTextFile(backupFileNameAuto);
        Park freshLoadedParkAuto = new Park();
        boolean loadSuccessAuto = freshLoadedParkAuto.loadParkFromTextFile(backupFileNameAuto);
        System.out.println("Save-status:" + saveResultAuto + " | Load-status:" + loadSuccessAuto);
        Park testBadFileParkAuto = new Park();
        testBadFileParkAuto.loadParkFromTextFile("file_never_exist_9999.txt");

        // PART8 Concurrent multi‑attraction
        System.out.println("\n PART8 DEMO Concurrent execution multiple attractions ");
        themeParkAuto.resetGlobalCounter();

        Visitor vR1 = new Visitor(801, "R1", 12, 130, "CityA");
        Visitor vR2 = new Visitor(802, "R2", 13, 135, "CityB");
        Visitor vR3 = new Visitor(803, "R3", 14, 140, "CityC");
        rollerCoasterRide.addVisitorToQueue(vR1);
        rollerCoasterRide.addVisitorToQueue(vR2);
        rollerCoasterRide.addVisitorToQueue(vR3);

        Visitor vS1 = new Visitor(901, "S1", 8, 110, "Town1");
        Visitor vS2 = new Visitor(902, "S2", 9, 115, "Town2");
        Visitor vS3 = new Visitor(903, "S3", 10, 120, "Town3");
        Visitor vS4 = new Visitor(904, "S4", 11, 125, "Town4");
        musicalShow.addVisitorToQueue(vS1);
        musicalShow.addVisitorToQueue(vS2);
        musicalShow.addVisitorToQueue(vS3);
        musicalShow.addVisitorToQueue(vS4);

        rollerCoasterRide.assignOperator(staffAlice);
        musicalShow.assignOperator(staffBob);

        List<Attraction> runConcurrentListAuto = Arrays.asList(rollerCoasterRide, musicalShow);
        themeParkAuto.runAttractionsConcurrent(runConcurrentListAuto, 2);
        System.out.println("FINAL PARK-WIDE GLOBAL-SERVED-TOTAL = " + themeParkAuto.getGlobalServedTotal());

        // Demo your extra 4 classes in auto script 
        System.out.println("\n DEMO EXTRA-ADDED FEATURE CLASSES (AUTOMATIC) ");
        Ticket dayTicketAuto = new Ticket(5001,"Day-Pass-Adult",79.99);
        System.out.println(dayTicketAuto);
        dayTicketAuto.useTicket();

        FoodTruck snackTruckAuto = new FoodTruck("FT01","Burger-Snack-Truck");
        snackTruckAuto.addMenuItem("CheeseBurger");
        snackTruckAuto.addMenuItem("Potato-Fries");
        snackTruckAuto.printWholeMenu();

        GiftShop souvenirShopAuto = new GiftShop("GS01","Park-Souvenir-Shop");
        souvenirShopAuto.addGiftProduct("Park-Keychain");
        souvenirShopAuto.addGiftProduct("Plush-Toy");
        souvenirShopAuto.showAllProducts();

        ParkDailyReport dailyReportAuto = new ParkDailyReport("2026-12-06");
        dailyReportAuto.printDailySummary(themeParkAuto.getEachAttractionServedSeatsCount().size(), distinctVisitorsSetAuto);

        System.out.println("\n AUTOMATED SCRIPT DEMO FINISHED ");
        System.out.println("Now entering manual admin menu for further testing.\n");

        // Scanner reads the administrator's menu choices from the console
        Scanner scannerAdmin = new Scanner(System.in);

        Staff staffAliceMenu = new Staff(101, "Alice Ride Operator", 28, "Ride Technician");
        Staff staffBobMenu = new Staff(102, "Show Manager Bob", 35, "Show‑Director");

        Visitor vAmyMenu = new Visitor(201, "Amy", 11, 145, "Brisbane");
        Visitor vBenMenu = new Visitor(202, "Ben", 42, 170, "GoldCoast");
        Visitor vChloeMenu = new Visitor(203, "Chloe", 20, 165, "Sydney");

        Ride rollerCoasterRideMenu = new Ride("R001", "BigRollerCoaster", 3, 10, 110);
        Show musicalShowMenu = new Show("S001", "Evening‑Musical‑Show", 4, 5, 80);
        Toilet publicRestRoomMenu = new Toilet("T001");

        Park themePark = new Park();
        themePark.registerAttraction(rollerCoasterRideMenu);
        themePark.registerAttraction(musicalShowMenu);

        Ticket dayTicket = new Ticket(5001, "Day-Pass-Adult", 79.99);
        FoodTruck snackTruck = new FoodTruck("FT01", "Burger-Snack-Truck");
        snackTruck.addMenuItem("CheeseBurger");
        snackTruck.addMenuItem("Potato-Fries");
        GiftShop souvenirShop = new GiftShop("GS01", "Park-Souvenir-Shop");
        souvenirShop.addGiftProduct("Park-Keychain");
        souvenirShop.addGiftProduct("Plush-Toy");
        ParkDailyReport dailyReport = new ParkDailyReport("2026-12-06");

        // Keep showing the admin menu until the administrator chooses option 0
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

            // Guard against non-numeric menu input so the menu does not crash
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
                    System.out.println(staffAliceMenu);
                    System.out.println(staffBobMenu);
                    System.out.println("\n Visitor instances before sorting ");
                    System.out.println(vAmyMenu);
                    System.out.println(vBenMenu);
                    System.out.println(vChloeMenu);
                    List<Visitor> visitorListPart1Menu = new ArrayList<>(List.of(vAmyMenu, vBenMenu, vChloeMenu));
                    Collections.sort(visitorListPart1Menu);
                    System.out.println("\nVisitors SORT BY AGE:");
                    visitorListPart1Menu.forEach(System.out::println);
                    break;

                case 2:
                    System.out.println("\n PART 2 DEMO ");
                    rollerCoasterRideMenu.assignOperator(staffAliceMenu);
                    musicalShowMenu.assignOperator(staffBobMenu);
                    staffAliceMenu.performInspect(rollerCoasterRideMenu);
                    staffBobMenu.performInspect(publicRestRoomMenu);
                    break;

                case 3:
                    System.out.println("\n PART3 DEMO ");
                    rollerCoasterRideMenu.addVisitorToQueue(vAmyMenu);
                    rollerCoasterRideMenu.addVisitorToQueue(vBenMenu);
                    rollerCoasterRideMenu.addVisitorToQueue(vChloeMenu);
                    rollerCoasterRideMenu.printWaitingQueue();
                    rollerCoasterRideMenu.removeNextWaitingVisitor();
                    rollerCoasterRideMenu.printWaitingQueue();
                    break;

                case 4:
                    System.out.println("\n PART4 DEMO ");
                    rollerCoasterRideMenu.addVisitorToHistory(vAmyMenu);
                    rollerCoasterRideMenu.addVisitorToHistory(vBenMenu);
                    rollerCoasterRideMenu.addVisitorToHistory(vChloeMenu);
                    System.out.println("Is visitor vAmy present inside history? " + rollerCoasterRideMenu.visitorIsInHistory(vAmyMenu));
                    System.out.println("Total history-record count: " + rollerCoasterRideMenu.getHistoryRecordCount());
                    rollerCoasterRideMenu.printHistoryOriginalOrder();
                    rollerCoasterRideMenu.printHistorySortedByAge();
                    rollerCoasterRideMenu.printHistorySortedByNameThenId();
                    break;

                case 5:
                    System.out.println("\n PART5 DEMO ");
                    musicalShowMenu.assignOperator(staffBobMenu);
                    rollerCoasterRideMenu.addVisitorToQueue(vAmyMenu);
                    rollerCoasterRideMenu.addVisitorToQueue(vBenMenu);
                    rollerCoasterRideMenu.runOneCycle();
                    musicalShowMenu.runOneCycle();
                    rollerCoasterRideMenu.removeOperator();
                    rollerCoasterRideMenu.runOneCycle();
                    rollerCoasterRideMenu.assignOperator(staffAliceMenu);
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
                    
                    Visitor vR1Menu = new Visitor(801, "R1", 12, 130, "CityA");
                    Visitor vR2Menu = new Visitor(802, "R2", 13, 135, "CityB");
                    Visitor vR3Menu = new Visitor(803, "R3", 14, 140, "CityC");
                    rollerCoasterRideMenu.addVisitorToQueue(vR1Menu);
                    rollerCoasterRideMenu.addVisitorToQueue(vR2Menu);
                    rollerCoasterRideMenu.addVisitorToQueue(vR3Menu);
                    
                    Visitor vS1Menu = new Visitor(901, "S1", 8, 110, "Town1");
                    Visitor vS2Menu = new Visitor(902, "S2", 9, 115, "Town2");
                    Visitor vS3Menu = new Visitor(903, "S3", 10, 120, "Town3");
                    Visitor vS4Menu = new Visitor(904, "S4", 11, 125, "Town4");
                    musicalShowMenu.addVisitorToQueue(vS1Menu);
                    musicalShowMenu.addVisitorToQueue(vS2Menu);
                    musicalShowMenu.addVisitorToQueue(vS3Menu);
                    musicalShowMenu.addVisitorToQueue(vS4Menu);
                    
                    rollerCoasterRideMenu.assignOperator(staffAliceMenu);
                    musicalShowMenu.assignOperator(staffBobMenu);
                    
                    List<Attraction> runConcurrentList = Arrays.asList(rollerCoasterRideMenu, musicalShowMenu);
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
