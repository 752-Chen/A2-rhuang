/**
 * PROG2004 Object-Oriented Programming - Assessment 2
 * Theme park attraction and visitor management system.
 *
 * Author: Ruochen Huang
 * Student ID: 25258761
 *
 * Represents a member of park staff. A staff member can be assigned as the
 * operator of an attraction, and can inspect any object that implements the
 * Inspectable contract (for example a Ride or a Toilet).
 */
public class Staff {
    /** Unique numeric identifier of the staff member */
    private final int staffId;
    /** Staff member's name */
    private final String name;
    /** Staff member's age in years */
    private int age;
    /** Staff member's job role, e.g. Ride Technician or Show Director */
    private String role;

    /**
     * Constructs a Staff member with identity, personal details and role.
     *
     * @param staffId unique numeric ID of the staff member
     * @param name staff member's name
     * @param age staff member's age in years
     * @param role staff member's job role
     */
    public Staff(int staffId, String name, int age, String role) {
        this.staffId = staffId;
        this.name = name;
        this.age = age;
        this.role = role;
    }

    // Getters provide controlled read-only access to the staff member's data.

    // @return the staff member's unique ID
    public int getStaffId(){
        return staffId;
    }

    // @return the staff member's name 
    public String getName(){
        return name;
    }

    // @return the staff member's age in years 
    public int getAge(){
        return age;
    }

    // @return the staff member's job role 
    public String getRole(){
        return role;
    }

    /**
     * Carries out an inspection on the given Inspectable item.
     * The method depends only on the Inspectable interface, so it works for
     * unrelated types such as Ride and Toilet without knowing their concrete class.
     *
     * @param item the object to be inspected (a Ride, Toilet, etc.)
     */
    public void performInspect(Inspectable item) {
        System.out.println("\n[Staff " + this.name + "] starting inspection work.");
        item.inspect();
    }

    /**
     * Returns a readable one-line summary of the staff member for console output.
     *
     * @return a string containing all staff details
     */
    @Override
    public String toString(){
        return "Staff{" +
                "staffId=" + staffId +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", role=" + role +
                '}';
    }
}
