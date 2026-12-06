public interface Inspectable {
    void inspect();
    void close();
    void open();
    boolean isUnderInspection();
    String getInspectionResult();
}
