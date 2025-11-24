public class Main {
    public static void main(String[] args) {
        System.out.println("=== Remote Health Monitoring System (RHMS) ===\n");

        // 1. Create Objects (Actors)
        Doctor drSmith = new Doctor("D101", "John Smith", "Cardiologist");
        Patient janeDoe = new Patient("P205", "Jane Doe", "Hypertension");

        // 2. Create Device and Assign to Patient
        WearableDevice fitBit = new WearableDevice(5500);
        janeDoe.setDevice(fitBit);

        // 3. Display Roles (Demonstrating Polymorphism)
        drSmith.displayRole();
        janeDoe.displayRole();
        System.out.println("--------------------------------------------------");

        // 4. SCENARIO 1: Normal Vital Signs (No Alert)
        fitBit.recordVital(janeDoe, "Heart Rate", 80.0, drSmith);

        // 5. SCENARIO 2: Abnormal Heart Rate (Triggers Critical Alert)
        System.out.println("\n...Patient is exercising...");
        fitBit.recordVital(janeDoe, "Heart Rate", 125.0, drSmith);
        
        // 6. SCENARIO 3: Abnormal Temperature (Triggers Warning)
        System.out.println("\n...Recording new measurement...");
        fitBit.recordVital(janeDoe, "Temperature", 39.2, drSmith);
        
        System.out.println("\n=== Simulation Completed ===");
    }
}