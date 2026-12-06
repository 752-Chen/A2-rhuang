import java.util.Objects;

public class Visitor implements Comparable<Visitor>{
    private final int visitorId;
    private final String name;
    private int age;
    private String homeTown;

    public Visitor(int visitorId, String name, int age, String homeTown){
        this.visitorId = visitorId;
        this.name = name;
        this.age = age;
        this.homeTown = homeTown;
    }

    // Getters
    public int getVisitorId(){
        return visitorId;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getHomeTown(){
        return homeTown;
    }

    // First sorting method: by age
    @Override 
    public int compareTo(Visitor otherVisitor){
        return Integer.compare(this.age, otherVisitor.getAge());
    }

    // Second sorting method: Name + Visitor ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Visitor visitor = (Visitor) o;
        return visitorId == visitor.visitorId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(visitorId);
    }
    
    @Override
    public String toString() {
        return "Visitor{ID:" + visitorId + ", Name:'" + name + "', Age:" + age + ", Hometown:'" + homeTown + "'}";
    }
}
