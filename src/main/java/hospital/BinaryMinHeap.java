package hospital;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Independent binary min-heap implementation (student implementation, not algs4 code). */
public class BinaryMinHeap<T> {
    private final List<T> heap = new ArrayList<>();
    private final Comparator<T> comparator;
    public BinaryMinHeap(Comparator<T> comparator) { this.comparator = comparator; }
    public void insert(T value) {
        heap.add(value); swim(heap.size() - 1);
    }
    public T peek() { if (isEmpty()) throw new IllegalStateException("Heap is empty."); return heap.get(0); }
    public T removeMin() {
        if (isEmpty()) throw new IllegalStateException("Heap is empty.");
        T min = heap.get(0), last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) { heap.set(0, last); sink(0); }
        return min;
    }
    public boolean isEmpty() { return heap.isEmpty(); }
    public int size() { return heap.size(); }
    private void swim(int i) {
        while (i > 0) { int p = (i - 1) / 2; if (comparator.compare(heap.get(i), heap.get(p)) >= 0) break;
            swap(i, p); i = p; }
    }
    private void sink(int i) {
        while (2 * i + 1 < heap.size()) { int child = 2 * i + 1;
            if (child + 1 < heap.size() && comparator.compare(heap.get(child + 1), heap.get(child)) < 0) child++;
            if (comparator.compare(heap.get(i), heap.get(child)) <= 0) break;
            swap(i, child); i = child; }
    }
    private void swap(int i, int j) { T t = heap.get(i); heap.set(i, heap.get(j)); heap.set(j, t); }
}
