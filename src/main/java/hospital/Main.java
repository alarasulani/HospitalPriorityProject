package hospital;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    private static final HospitalSystem HOSPITAL = new HospitalSystem();
    public static void main(String[] args) {
        String dataPath = args.length > 0 ? args[0] : "data/patients.csv";
        try {
            List<Patient> initial = PatientData.load(dataPath);
            int loaded=0; for(Patient p:initial) if(HOSPITAL.register(p)) loaded++;
            System.out.println("Hospital Priority Management System");
            System.out.println("Loaded " + loaded + " simulated patients from " + dataPath + ".");
        } catch (Exception e) {
            System.out.println("Dataset was not loaded: " + e.getMessage());
            System.out.println("You can still register patients manually.");
        }
        boolean running=true;
        while(running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Register a new patient\n2. Treat next patient\n3. Show waiting list\n4. Search patient by ID\n5. Show treated patients\n6. Compare Priority Queue vs FIFO\n7. Run performance benchmark\n8. Generate 100 sample patients\n0. Exit");
            int choice=readInt("Choose: ");
            switch(choice) {
                case 1 -> registerPatient();
                case 2 -> { Patient p=HOSPITAL.treatNext(); System.out.println(p==null?"No patients are waiting.":"Now treating: "+p); }
                case 3 -> { List<Patient> list=HOSPITAL.waitingInPriorityOrder(); if(list.isEmpty())System.out.println("Waiting list is empty."); else list.forEach(System.out::println); }
                case 4 -> searchPatient();
                case 5 -> { List<Patient> list=HOSPITAL.treatedPatients(); if(list.isEmpty())System.out.println("No patients treated yet."); else list.forEach(System.out::println); }
                case 6 -> comparePolicies();
                case 7 -> PerformanceBenchmark.run();
                case 8 -> { PatientData.generate("data/generated_patients.csv",100); System.out.println("Created data/generated_patients.csv. Restart with that path to load it."); }
                case 0 -> { running=false; System.out.println("Goodbye."); }
                default -> System.out.println("Invalid menu option. Choose 0–8.");
            }
        }
    }
    private static void registerPatient() {
        String id=readText("Patient ID: "); if(HOSPITAL.contains(id)){System.out.println("That ID already exists.");return;}
        String name=readText("Patient name: "); int urgency=readInt("Urgency (1=Critical ... 5=Non-urgent): ");
        int arrival=readInt("Arrival minute (non-negative): ");
        try { Patient p=new Patient(id,name,urgency,arrival); HOSPITAL.register(p); System.out.println("Patient registered successfully."); }
        catch(IllegalArgumentException e){System.out.println("Invalid patient: "+e.getMessage());}
    }
    private static void searchPatient() { String id=readText("Enter patient ID: "); Patient p=HOSPITAL.find(id); System.out.println(p==null?"Patient not found.":p.toString()); }
    private static void comparePolicies() {
        String path=readText("Dataset path [data/patients.csv]: "); if(path.isBlank())path="data/patients.csv";
        try {
            List<Patient> data=PatientData.load(path); int service=readInt("Service time per patient in minutes [10]: "); if(service<=0){System.out.println("Service time must be positive.");return;}
            SimulationResult p=HospitalSystem.simulatePriority(data,service), f=HospitalSystem.simulateFIFO(data,service);
            printResult(p); printResult(f);
            System.out.println("Interpretation: the priority policy favours urgent cases; FIFO preserves arrival order. Neither policy is universally best for every patient.");
        } catch(Exception e){System.out.println("Could not run comparison: "+e.getMessage());}
    }
    private static void printResult(SimulationResult r) {
        System.out.printf("\n%s | Treated: %d | Average wait: %.2f min | Maximum wait: %d min%n",r.policy,r.treated,r.averageWait,r.maximumWait);
        System.out.println("Urgency | Average wait | Maximum wait");
        for(int i=1;i<=5;i++)System.out.printf("%7d | %12.2f | %12d%n",i,r.averageByUrgency[i],r.maximumByUrgency[i]);
    }
    private static String readText(String prompt){System.out.print(prompt);return SC.nextLine().trim();}
    private static int readInt(String prompt){while(true){System.out.print(prompt);String s=SC.nextLine().trim();try{return Integer.parseInt(s);}catch(NumberFormatException e){System.out.println("Please enter a whole number.");}}}
}
