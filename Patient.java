public class Patient extends Person {
    private String condition; // e.g., Hypertension, Diabetes
    private WearableDevice device; // Association with Device

    public Patient(String id, String name, String condition) {
        super(id, name);
        this.condition = condition;
    }

    // Link a device to the patient
    public void setDevice(WearableDevice device) {
        this.device = device;
    }

    public String getCondition() {
        return condition;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Patient [Condition: " + condition + "]");
    }
}