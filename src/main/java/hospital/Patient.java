package hospital;

/** A simulated patient waiting for emergency care. Lower urgency numbers mean greater urgency. */
public class Patient {
    private final String id;
    private final String name;
    private final int urgency;
    private final int arrivalMinute;
    private String status;

    public Patient(String id, String name, int urgency, int arrivalMinute) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Patient ID cannot be empty.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Patient name cannot be empty.");
        if (urgency < 1 || urgency > 5) throw new IllegalArgumentException("Urgency must be between 1 and 5.");
        if (arrivalMinute < 0) throw new IllegalArgumentException("Arrival minute cannot be negative.");
        this.id = id.trim(); this.name = name.trim(); this.urgency = urgency;
        this.arrivalMinute = arrivalMinute; this.status = "WAITING";
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public int getUrgency() { return urgency; }
    public int getArrivalMinute() { return arrivalMinute; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    @Override public String toString() {
        return String.format("ID: %-6s | Name: %-18s | Urgency: %d (%s) | Arrival: %d | Status: %s",
                id, name, urgency, urgencyLabel(urgency), arrivalMinute, status);
    }
    public static String urgencyLabel(int level) {
        return switch (level) { case 1 -> "Critical"; case 2 -> "Very urgent"; case 3 -> "Urgent";
            case 4 -> "Standard"; default -> "Non-urgent"; };
    }
}
