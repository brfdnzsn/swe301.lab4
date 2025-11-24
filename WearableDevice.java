public class WearableDevice {
    private int deviceId;
    private boolean isActive;
    
    public WearableDevice(int deviceId) {
        this.deviceId = deviceId;
        this.isActive = true;
    }

    // Record data and check for abnormalities
    public void recordVital(Patient patient, String type, double value, Doctor assignedDoctor) {
        if (!isActive) return;

        VitalSign newSign = new VitalSign(type, value);
        System.out.println("[Device ID: " + deviceId + "] Recorded: " + newSign + " -> " + patient.getName());

        // Check for abnormalities (Business Logic)
        checkAbnormality(newSign, patient, assignedDoctor);
    }

    private void checkAbnormality(VitalSign sign, Patient p, Doctor d) {
        // Logic: Heart Rate > 100 is Critical
        if (sign.getType().equalsIgnoreCase("Heart Rate") && sign.getValue() > 100) {
            sendAlert(d, p, "CRITICAL: High Heart Rate Detected! (" + sign.getValue() + ")");
        }
        // Logic: Temperature > 38.0 is Warning
        else if (sign.getType().equalsIgnoreCase("Temperature") && sign.getValue() > 38.0) {
            sendAlert(d, p, "WARNING: High Temperature Detected! (" + sign.getValue() + ")");
        }
    }

    private void sendAlert(Doctor d, Patient p, String msg) {
        System.out.println("\n!!! SYSTEM ALERT TRIGGERED !!!");
        d.reviewAlert(msg, p);
        System.out.println("--------------------------------------------------");
    }
}