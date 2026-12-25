# Manual test plan

Run `mvn exec:java` and perform these tests. Record actual output and capture screenshots for the report.

| ID | Test | Input/action | Expected result |
|---|---|---|---|
| T1 | Load dataset | Start with default settings | 120 patient records loaded; no duplicate IDs |
| T2 | Priority ordering | Register P-A urgency 4, P-B urgency 1, P-C urgency 2 | Waiting list orders P-B, P-C, P-A |
| T3 | Equal urgency tie | Register two urgency-2 patients with arrival 15 and 8 | Earlier arrival is treated first |
| T4 | Duplicate ID | Register an ID already in the system | Registration is rejected; existing record remains |
| T5 | Invalid urgency | Register a patient with urgency 0 or 6 | Validation message; patient is not registered |
| T6 | Empty queue | Treat next patient when no one is waiting | “No patients are waiting.” |
| T7 | Unknown patient | Search for ID `NOTFOUND` | “Patient not found.” |
| T8 | Policy comparison | Run option 6 on the same dataset | Both policies process the same number of patients and report wait statistics |
| T9 | Independent heap | Insert urgency 4, 1, 3; repeatedly remove-min | Removal order is 1, 3, 4 |

For a clean test of T2–T7, use a small temporary CSV or start with an empty test dataset. Record actual results; do not claim a test passed until you run it.
