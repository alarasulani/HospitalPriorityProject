# Technical Report: Hospital Patient Priority Management System

**Student:** [Alara Shulani]  
**Course:** Data Structures  
**Academic year:** 2026/2027  
**Instructor:** Asst. Prof. Dr. Afan Hasan  
**Project:** Suggested Project 5 – Hospital Patient Priority Management System  
**GitHub Repository:** [**GitHub Repository:** https://github.com/alarasulani/HospitalPriorityProject]

## 1. Introduction and project objectives

Emergency departments must decide which waiting patient should receive attention next. A simple first-in-first-out line does not consider medical urgency. This project simulates a triage waiting list in which urgency is the primary ordering rule and arrival time breaks ties.

The objectives are to apply priority queues, FIFO queues, symbol tables, comparators and a heap algorithm in a Java application, and to compare priority-based processing with FIFO processing.

## 2. Problem definition

Each patient has a unique ID, name, urgency level from 1 to 5, arrival minute and status. Level 1 is critical and level 5 is non-urgent.

The system allows users to register patients, select the next patient, display the waiting list, search by ID and view treated patients. The same patient dataset is processed under a priority policy and an ordinary FIFO policy so their outcomes can be compared.

## 3. Functional requirements

1. Register a patient with a unique ID, name, valid urgency and non-negative arrival time.
2. Reject duplicate IDs and invalid values.
3. Select the next patient by urgency, then arrival time, then ID.
4. Display the waiting list in priority order.
5. Search for a patient by ID.
6. Keep a list of treated patients.
7. Compare Priority Queue and FIFO policies on the same records.
8. Report average and maximum waiting times overall and by urgency.
9. Measure queue operation time for increasing input sizes.

## 4. System design and UML class diagram

The application uses a console menu. `Patient` stores patient data. `PatientComparator` defines the triage order. `HospitalSystem` manages registration, lookup and treatment. `PatientData` reads and generates CSV records. `BinaryMinHeap` contains the independently written heap algorithm. `PerformanceBenchmark` measures data-structure operations, while `Main` connects the components through the menu.

The project is divided into separate classes to make the code easier to understand, maintain and test.

The UML class diagram is provided in `UML_Diagram.png`. The source description is available in `UML.md`.

**Figure 1. UML Class Diagram**

[Insert UML_Diagram.png here.]

## 5. Selected algorithms and data structures

| Structure / algorithm | Use | Main operation cost |
|---|---|---|
| algs4 MinPQ | Select most urgent waiting patient | Insert O(log N), delete-min O(log N), peek-min O(1) |
| algs4 Queue | FIFO baseline | Enqueue O(1), dequeue O(1) |
| algs4 HashST | Find patient by ID | Expected O(1) under hashing assumptions |
| Comparator | Compare urgency, arrival and ID | O(1) |
| Own binary min-heap | Independently implement priority-queue core | Insert O(log N), remove-min O(log N), peek O(1) |

The comparator first compares urgency in ascending order, so level 1 is selected before level 2. If urgency is equal, the smaller arrival minute is selected. Patient ID provides deterministic ordering if both values are equal.

### Independent algorithm

`BinaryMinHeap<T>` is implemented from scratch using an array-backed list.

Insertion appends the new value and calls `swim` to exchange it with its parent while it has higher priority.

`removeMin` saves the root, moves the last item to the root and calls `sink` to restore heap order.

The implementation uses a comparator and is independent of the algs4 `MinPQ` implementation.

## 6. Implementation details

The project is written in Java and divided into multiple classes. The application loads the supplied CSV dataset using algs4 `In`; generated CSV output uses algs4 `Out`.

The live application stores waiting patients in `MinPQ` and stores ID-to-patient mappings in `HashST`.

Input validation prevents empty IDs and names, urgency outside 1–5, negative arrival times and duplicate IDs.

The console menu supports:

- Registering new patients.
- Treating the next patient.
- Displaying the waiting list.
- Searching for patients by ID.
- Displaying treated patients.
- Comparing Priority Queue and FIFO.
- Running performance benchmarks.
- Generating 100 sample patients.

## 7. Algorithm comparison and complexity analysis

The required comparison is Priority Queue vs ordinary FIFO Queue. Both policies receive the same patient records and use the same service duration.

For each patient, service begins at the later of the current simulated clock and the patient's arrival minute. Waiting time is service-start time minus arrival time.

The program reports average and maximum waiting times overall and separately by urgency levels 1–5.

The priority queue is appropriate when urgent patients must be selected before less urgent patients. Its insert and remove-min operations cost O(log N).

FIFO preserves arrival order and supports enqueue and dequeue in O(1), but it does not account for urgency.

The priority policy can reduce waits for critical patients while increasing waits for less urgent patients. This is an expected trade-off, not a claim that one policy is best for every patient.

For N patients, building and draining a binary-heap priority queue costs O(N log N) in this implementation. Enqueuing and draining a FIFO queue costs O(N). Both structures store N patients, so their space complexity is O(N). HashST uses O(N) space for patient records.

## 8. Testing methodology and results

The application was tested using the IntelliJ console. Different menu options were executed to check patient registration, input validation, treatment, patient history, searching and queue comparison.

The following results were observed during testing:

| Test | Expected result | Actual result |
|---|---|---|
| Dataset processing | Process patient records | 120 patients processed in comparison |
| Priority treatment | Critical patients selected first | Passed – P011 and P013 were treated first among the observed patients |
| Tie-breaking | Earlier arrival first | Not yet independently verified |
| Duplicate ID | Rejected | Not yet independently verified |
| Invalid urgency | Rejected | Passed – urgency 6 was rejected |
| Empty queue | Safe message | Not yet independently verified |
| Unknown patient ID | Not-found message | Passed – P999 was not found |
| Patient treatment | Patient status changes to treated | Passed – P011 and P013 were treated |
| Treated patients history | Display treated patients | Passed – both treated patients appeared |
| Priority vs FIFO | Generate waiting-time comparison | Passed – results generated for 120 patients |

The tests confirmed that the application can reject invalid urgency values, handle unknown patient IDs, process patients and display treatment history.

Further manual tests are recommended for duplicate IDs, empty queues and tie-breaking.

**Figure 2. Invalid urgency validation**

[Insert screenshot showing urgency 6 being rejected.]

**Figure 3. Patient treatment**

[Insert screenshot showing P011 or P013 being treated.]

**Figure 4. Treated patients history**

[Insert screenshot showing the treated patients list.]

**Figure 5. Priority Queue vs FIFO comparison**

[Insert screenshot showing the waiting-time comparison.]

## 9. Performance evaluation

The performance benchmark was executed using menu option 7 in IntelliJ.

The benchmark measures insertion and removal operations for three implementations:

- algs4 MinPQ
- algs4 FIFO Queue
- Own binary heap

Two benchmark runs were recorded. The following table presents the arithmetic mean of those two measurements for each dataset size.

All measurements are in nanoseconds (ns).

| Number of patients | algs4 MinPQ (2-run mean ns) | algs4 FIFO Queue (2-run mean ns) | Own heap (2-run mean ns) |
|---:|---:|---:|---:|
| 100 | 376,450 | 7,450 | 48,650 |
| 500 | 178,550 | 23,300 | 220,600 |
| 1,000 | 309,050 | 50,350 | 287,150 |
| 5,000 | 1,741,750 | 115,900 | 1,419,150 |
| 10,000 | 1,963,000 | 111,500 | 1,974,300 |

These values are averages of two recorded runs, not three or more independent runs.

### Performance interpretation

The results show that the FIFO queue generally has lower operation time than the priority queue and the independently implemented binary heap.

This is expected because FIFO does not need to maintain priority order after each insertion or removal.

The MinPQ and the own binary heap perform additional operations to preserve heap order. Therefore, they have higher operation costs but provide priority-based patient selection.

The measurements also show some variation between runs, especially for larger datasets. This can be caused by JVM execution, memory management and other system activity.

The results support the theoretical complexity analysis, although more benchmark repetitions would provide a more reliable evaluation.

**Figure 6. Performance benchmark results**

[Insert screenshot showing the performance benchmark output.]

## 10. Conclusion and possible improvements

The project demonstrates how data structures affect application behaviour in a hospital patient management simulation.

A priority queue selects patients according to medical urgency, while FIFO preserves arrival order. The symbol table supports patient lookup, and the independently implemented binary heap demonstrates the core mechanics behind a priority queue.

The testing results demonstrate that the application can process patients, reject invalid urgency values, search for patients, maintain treatment history and compare two queue policies.

The performance evaluation also demonstrates the difference between priority-based and FIFO operations.

Possible future improvements include persistent database storage, real timestamps instead of simulated minutes, updating patient urgency, patient cancellation and a graphical user interface.

This project is an educational simulation and is not intended for real clinical decisions.

## 11. References

1. Sedgewick, R. and Wayne, K. *Algorithms, 4th Edition*. Princeton University. https://algs4.cs.princeton.edu/home/
2. Princeton Algorithms, 4th Edition, Java library documentation. https://algs4.cs.princeton.edu/code/
3. Data Structures – Individual Term Project, Assignment Brief and Project Catalogue, 2026/2027, Project 5 and common requirements (pages 15–16, 27, 29–31).

---

## Appendix: Submission information

**GitHub Repository:** [Insert your repository URL]

**Project files:**
- Java source files
- `pom.xml`
- `UML.md`
- `UML_Diagram.png`
- `MANUAL_TESTS.md`
- `TECHNICAL_REPORT.md`

**Evidence:** Screenshots of application execution and benchmark results should accompany the report.