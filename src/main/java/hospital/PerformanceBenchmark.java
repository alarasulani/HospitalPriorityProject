package hospital;
import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.Queue;
import java.util.ArrayList;
import java.util.List;

/** Measures insertion plus removal for the two queue policies and the independent heap. */
public final class PerformanceBenchmark {
    private PerformanceBenchmark() {}
    public static void run() {
        int[] sizes = {100, 500, 1000, 5000, 10000};
        System.out.println("\nPERFORMANCE: insertion + removal (nanoseconds; one run, indicative only)");
        System.out.printf("%10s %18s %18s %18s%n", "Patients", "algs4 MinPQ", "algs4 FIFO", "Own binary heap");
        for (int n : sizes) {
            List<Patient> data = sample(n); PatientComparator cmp = new PatientComparator();
            long a = System.nanoTime(); MinPQ<Patient> pq = new MinPQ<>(cmp); for(Patient p:data)pq.insert(p); while(!pq.isEmpty())pq.delMin(); a=System.nanoTime()-a;
            long b = System.nanoTime(); Queue<Patient> q = new Queue<>(); for(Patient p:data)q.enqueue(p); while(!q.isEmpty())q.dequeue(); b=System.nanoTime()-b;
            long c = System.nanoTime(); BinaryMinHeap<Patient> heap = new BinaryMinHeap<>(cmp); for(Patient p:data)heap.insert(p); while(!heap.isEmpty())heap.removeMin(); c=System.nanoTime()-c;
            System.out.printf("%10d %18d %18d %18d%n",n,a,b,c);
        }
        System.out.println("Repeat several times and report averages for a more reliable evaluation.");
    }
    private static List<Patient> sample(int n) {
        List<Patient> list = new ArrayList<>(n);
        for(int i=0;i<n;i++) list.add(new Patient("B"+i,"Benchmark Patient "+i,(i*7%5)+1,i));
        return list;
    }
}
