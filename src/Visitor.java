import java.util.Objects;

/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Represents a visitor to the theme park.
 * Implements Comparable so visitors can be ordered by age.
 * equals() and hashCode() are based on visitorId, so two objects
 * describing the same person are treated as the same visitor in a Set,
 * which lets the park count each distinct visitor only once.
 */
public class Visitor implements Comparable<Visitor>{
    /** Unique numeric identifier of the visitor */
    private final int visitorId;
    /** Visitor's full name */
    private final String name;
    /** Visitor's age in years, used for minimum-age eligibility checks */
    private int age;
    /** Visitor's height in centimetres, used for minimum-height eligibility checks */
    private final int heightCm;
    /** Visitor's home town, recorded as extra descriptive information */
    private String homeTown;

    /**
     * Constructs a Visitor with identity, personal details and home town.
     *
     * @param visitorId unique numeric ID of the visitor
     * @param name visitor's name
     * @param age visitor's age in years
     * @param heightCm visitor's height in centimetres
     * @param homeTown visitor's home town
     */
    public Visitor(int visitorId, String name, int age, int heightCm, String homeTown){
        this.visitorId = visitorId;
        this.name = name;
        this.age = age;
        this.heightCm = heightCm;
        this.homeTown = homeTown;
    }

    // Getters: external code can read the fields but cannot set them directly,
    // so a Visitor object can never be placed into an invalid state.

    // @return the visitor's unique ID /
    public int getVisitorId(){
        return visitorId;
    }

    // @return the visitor's name
    public String getName(){
        return name;
    }

    // @return the visitor's age in years 
    public int getAge(){
        return age;
    }

    // @return the visitor's home town 
    public String getHomeTown(){
        return homeTown;
    }

    // @return the visitor's height in centimetres 
    public int getHeightCm(){
        return heightCm;
    }

    /**
     * First built-in ordering: compares visitors by age (ascending).
     * Implemented through Comparable so Collections.sort() can use it directly.
     *
     * @param otherVisitor the visitor to compare against
     * @return a negative integer, zero, or a positive integer if this visitor
     *         is younger than, equal to, or older than the other visitor
     */
    @Override
    public int compareTo(Visitor otherVisitor){
        return Integer.compare(this.age, otherVisitor.getAge());
    }

    /**
     * Two visitors are considered the same person when their visitorId matches.
     * This definition must be consistent with hashCode() so collections such
     * as HashSet and HashMap can detect duplicates correctly.
     *
     * @param o the object to compare with this visitor
     * @return true if both objects are visitors with the same visitorId
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Visitor visitor = (Visitor) o;
        return visitorId == visitor.visitorId;
    }

    /** 
     * @return the hash code derived from visitorId, matching equals() 
    */
    @Override
    public int hashCode() {
        return Objects.hash(visitorId);
    }

    /**
     * Returns a readable one-line summary of the visitor for console output.
     *
     * @return a string containing all visitor details
     */
    @Override
    public String toString() {
        return "Visitor{ID:" + visitorId + ", Name:'" + name + "', Age:" + age + ", Height:" + heightCm + "cm" + ", Hometown:'" + homeTown + "'}";
    }
}
