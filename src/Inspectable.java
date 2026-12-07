/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Inspectable is a shared contract for any park object that staff can inspect
 * for safety or hygiene. It is implemented by unrelated types: Ride (an
 * attraction) and Toilet (a facility), which do not share a common ancestor.
 * An inspectable object records the inspection result and is closed while the
 * inspection is underway, then reopened afterwards.
 */
public interface Inspectable {
    // Performs the inspection and records its outcome.
    void inspect();

    // Closes the object so it cannot be used until the inspection finishes .
    void close();

    // Reopens the object after the inspection has finished.
    void open();

    /**
     * Reports whether the object is currently being inspected.
     *
     * @return true if the object is closed under inspection
     */
    boolean isUnderInspection();

    /**
     * Returns the recorded result text of the most recent inspection.
     *
     * @return a human-readable inspection result message
     */
    String getInspectionResult();
}
