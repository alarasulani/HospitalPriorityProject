package hospital;
import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.Out;
import java.util.ArrayList;
import java.util.List;

/** CSV input/output helpers using Princeton algs4 In and Out. */
public final class PatientData {
    private PatientData() {}
    public static List<Patient> load(String path) {
        List<Patient> patients = new ArrayList<>();
        In in = new In(path);
        if (!in.exists()) throw new IllegalArgumentException("Cannot find dataset: " + path);
        if (!in.isEmpty()) in.readLine(); // header
        while (!in.isEmpty()) {
            String line = in.readLine();
            if (line == null || line.isBlank()) continue;
            String[] p = line.split(",", -1);
            if (p.length != 4) throw new IllegalArgumentException("Invalid CSV row: " + line);
            patients.add(new Patient(p[0], p[1], Integer.parseInt(p[2]), Integer.parseInt(p[3])));
        }
        return patients;
    }
    public static void generate(String path, int count) {
        Out out = new Out(path); out.println("id,name,urgency,arrivalMinute");
        String[] first = {"Alex", "Mira", "Daniel", "Sara", "Luka", "Elena", "Noah", "Amira", "Marko", "Lea"};
        String[] last = {"Smith", "Brown", "Petrova", "Hoxha", "Miller", "Jovanov", "Ali", "Clark", "Rossi", "Adams"};
        for (int i = 1; i <= count; i++) {
            int urgency = ((i * 7 + i / 3) % 5) + 1;
            int arrival = (i - 1) * 2;
            out.println(String.format("P%03d,%s %s,%d,%d", i, first[(i-1)%10], last[(i*3-1)%10], urgency, arrival));
        }
        out.close();
    }
}
