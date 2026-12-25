# Hospital Patient Priority Management System

**Course:** Data Structures | **Language:** Java 17+ | **Library:** Princeton `algs4` 4th edition

## Project summary
A console-based emergency department simulation. Patients are ordered by urgency (1 = critical, 5 = non-urgent); ties are resolved by earlier arrival time and then patient ID. The program supports registration, treating the next patient, a waiting-list view, patient lookup, treated-patient history, a Priority Queue vs FIFO comparison, and performance measurements.

## Data structures and algorithms
- `edu.princeton.cs.algs4.MinPQ<Patient>`: live triage queue and priority-policy simulation.
- `edu.princeton.cs.algs4.Queue<Patient>`: FIFO simulation.
- `edu.princeton.cs.algs4.HashST<String, Patient>`: patient ID lookup.
- `PatientComparator`: urgency, arrival time, ID ordering.
- `BinaryMinHeap<T>`: independent binary min-heap implemented from scratch (swim, sink, insert, remove-min).
- `In` and `Out` from algs4: CSV loading and sample-data generation.

## Requirements
- JDK 17 or newer.
- Maven 3.8+.
- Internet access on the first Maven build so Maven can download the Princeton algs4 dependency.

## Run
From this folder:

```bash
mvn clean compile
mvn exec:java
```

The default dataset is `data/patients.csv` (120 simulated records). To load a different CSV:

```bash
mvn exec:java -Dexec.args="data/patients.csv"
```

CSV format: `id,name,urgency,arrivalMinute`. Urgency must be 1–5; arrival minute must be non-negative; IDs must be unique.

## Menu
1. Register a new patient
2. Treat next patient
3. Show waiting list
4. Search patient by ID
5. Show treated patients
6. Compare Priority Queue vs FIFO
7. Run performance benchmark
8. Generate 100 sample patients
0. Exit

## Comparison method
The comparison processes the same patient records under two policies. The Priority Queue policy selects the smallest urgency value first; FIFO processes records in arrival order. Each treatment consumes the same configurable number of simulated minutes. Waiting time is the service-start minute minus the patient's arrival minute. The report prints average and maximum waiting times overall and by urgency level.

## Performance evaluation
Menu option 7 measures insertion plus removal for algs4 MinPQ, algs4 FIFO Queue, and the independently implemented heap at 100, 500, 1,000, 5,000 and 10,000 patients. Run it at least three times and report the average, since single-run nanosecond timings are affected by JVM warm-up and machine load. Do not treat one run as a universal result.

## Testing
See `docs/TECHNICAL_REPORT.md` section 8 and `tests/MANUAL_TESTS.md`. Save screenshots or terminal output from your own run as evidence.

## Individual-work note
This is a starter implementation prepared to help explain the course concepts. Read every class, run the tests, adapt the design, and be ready to explain it. The assignment is individually graded; do not submit code or report text you cannot explain. Replace the report's performance-result placeholders with your own measured results and add your own screenshots and GitHub repository URL.
