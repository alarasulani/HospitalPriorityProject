```mermaid
classDiagram
    class Patient {
      -String id
      -String name
      -int urgency
      -int arrivalMinute
      -String status
      +urgencyLabel(int) String
    }
    class PatientComparator {
      +compare(Patient, Patient) int
    }
    class HospitalSystem {
      -MinPQ~Patient~ priorityQueue
      -Queue~Patient~ arrivalQueue
      -HashST~String,Patient~ patientsById
      -List~Patient~ treated
      +register(Patient) boolean
      +find(String) Patient
      +treatNext() Patient
      +waitingInPriorityOrder() List
      +simulatePriority(List, int) SimulationResult
      +simulateFIFO(List, int) SimulationResult
    }
    class BinaryMinHeap~T~ {
      -List~T~ heap
      +insert(T) void
      +peek() T
      +removeMin() T
      -swim(int) void
      -sink(int) void
    }
    class PatientData {
      +load(String) List
      +generate(String, int) void
    }
    class SimulationResult
    class Main
    class PerformanceBenchmark
    HospitalSystem --> Patient
    HospitalSystem --> PatientComparator
    HospitalSystem --> SimulationResult
    PatientComparator ..> Patient
    PatientData ..> Patient
    BinaryMinHeap ..> Patient
    Main --> HospitalSystem
    Main --> PatientData
    Main --> PerformanceBenchmark

