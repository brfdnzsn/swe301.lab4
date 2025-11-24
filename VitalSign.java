public class VitalSign {
    private String type; // e.g., "Heart Rate", "Temperature"
    private double value;

    public VitalSign(String type, double value) {
        this.type = type;
        this.value = value;
    }

    public String getType() {
        return type;
    }

    public double getValue() {
        return value;
    }
    
    @Override
    public String toString() {
        return type + ": " + value;
    }
}