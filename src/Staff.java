/**
 * PROG2004 A2 Assignment Staff class
 * Staff
 */
public class Staff {
    private final int staffId;
    private final String name;
    private int age;
    private String role;

    public Staff(int staffId, String name, int age, String role) {
        this.staffId = staffId;
        this.name = name;
        this.age = age;
        this.role = role;
    }

    // Getter
    public int getStaffId(){
        return staffId;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getrole(){
        return role;
    }

    public void performInspect(Inspectable item) {
        System.out.println("\n[Staff " + this.name + "] starting inspection work.");
        item.inspect();
    }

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
