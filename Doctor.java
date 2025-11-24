public class Doctor extends Person {
    private String specialization;

    public Doctor(String id, String name, String specialization) {
        super(id, name); // Calls the parent constructor
        this.specialization = specialization;
    }

    // Method to simulate the doctor reviewing an alert
    public void reviewAlert(String alertMessage, Patient patient) {
        System.out.println(">> DOCTOR PORTAL: Dr. " + getName() + " (" + specialization + ")");
        System.out.println("   Patient: " + patient.getName());
        System.out.println("   Alert Message: " + alertMessage);
        System.out.println("   Action: Sending recommendations to patient...\n");
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Doctor [Specialization: " + specialization + "]");
    }
}