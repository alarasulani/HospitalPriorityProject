package hospital;
import java.util.Comparator;

/** Orders patients by urgency first, then arrival time, then ID for deterministic ties. */
public class PatientComparator implements Comparator<Patient> {
    @Override public int compare(Patient a, Patient b) {
        int c = Integer.compare(a.getUrgency(), b.getUrgency());
        if (c != 0) return c;
        c = Integer.compare(a.getArrivalMinute(), b.getArrivalMinute());
        return c != 0 ? c : a.getId().compareTo(b.getId());
    }
}
