package hospital;

import edu.princeton.cs.algs4.LinearProbingHashST;
import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.Queue;
import java.util.ArrayList;
import java.util.List;

/** Main application model. Princeton algs4 structures are used for the live system. */
public class HospitalSystem {
    private final MinPQ<Patient> priorityQueue = new MinPQ<>(new PatientComparator());
    private final Queue<Patient> arrivalQueue = new Queue<>();
    private final LinearProbingHashST<String, Patient> patientsById =
            new LinearProbingHashST<>();
    private final List<Patient> treated = new ArrayList<>();
    public boolean register(Patient p) {
        if (patientsById.contains(p.getId())) return false;
        patientsById.put(p.getId(), p); priorityQueue.insert(p); arrivalQueue.enqueue(p); return true;
    }
    public Patient find(String id) { return patientsById.get(id); }
    public boolean contains(String id) { return patientsById.contains(id); }
    public int waitingCount() { return priorityQueue.size(); }
    public Patient treatNext() {
        if (priorityQueue.isEmpty()) return null;
        Patient p = priorityQueue.delMin(); p.setStatus("TREATED"); treated.add(p); return p;
    }
    public List<Patient> waitingInPriorityOrder() {
        MinPQ<Patient> copy = new MinPQ<>(new PatientComparator());
        for (Patient p : priorityQueue) copy.insert(p);
        List<Patient> result = new ArrayList<>(); while (!copy.isEmpty()) result.add(copy.delMin()); return result;
    }
    public List<Patient> treatedPatients() { return new ArrayList<>(treated); }
    public static SimulationResult simulatePriority(List<Patient> input, int serviceMinutes) {
        MinPQ<Patient> pq = new MinPQ<>(new PatientComparator()); for (Patient p : input) pq.insert(p);
        return calculate("Priority Queue", pq, serviceMinutes);
    }
    public static SimulationResult simulateFIFO(List<Patient> input, int serviceMinutes) {
        Queue<Patient> q = new Queue<>(); for (Patient p : input) q.enqueue(p);
        return calculate("FIFO Queue", q, serviceMinutes);
    }
    private static SimulationResult calculate(String name, Object structure, int serviceMinutes) {
        int clock = inputStart(structure), total = 0, max = 0, count = 0;
        long[] sum = new long[6]; int[] n = new int[6], maxBy = new int[6];
        while (hasNext(structure)) {
            Patient p = next(structure); clock = Math.max(clock, p.getArrivalMinute());
            int wait = clock - p.getArrivalMinute(); clock += serviceMinutes;
            total += wait; max = Math.max(max, wait); sum[p.getUrgency()] += wait; n[p.getUrgency()]++;
            maxBy[p.getUrgency()] = Math.max(maxBy[p.getUrgency()], wait); count++;
        }
        double[] avg = new double[6]; for (int i=1;i<=5;i++) if(n[i]>0) avg[i]=(double)sum[i]/n[i];
        return new SimulationResult(name, count, count==0?0:(double)total/count, max, avg, maxBy);
    }
    private static int inputStart(Object s) { return 0; }
    private static boolean hasNext(Object s) { return s instanceof MinPQ<?> p ? !p.isEmpty() : !((Queue<?>)s).isEmpty(); }
    private static Patient next(Object s) { return s instanceof MinPQ<?> p ? (Patient)p.delMin() : (Patient)((Queue<?>)s).dequeue(); }
}
