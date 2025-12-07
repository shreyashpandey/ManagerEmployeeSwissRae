# ManagerEmployee Analyzer

This application analyzes an organizational CSV structure for:

- Salary rule validation
- Reporting depth rule validation

## Rules

### 1. Salary Rules
Each manager must earn **at least 20% more** than the average of their direct subordinates
and **no more than 50% more**.

### 2. Depth Rule
An employee must not have **more than 4 managers above them** in the chain to the CEO.

---

## Build & Run

### Build:

mvn clean package

### Run:

mvn exec:java -Dexec.mainClass=com.swissrae.App

## Tests

Test datasets are located in:

src/test/resources/


---

## Assumptions

- CEO has no managerId
- Cyclic reporting structures are treated as invalid
- Salary rule only applies when at least one subordinate exists
- File size <= 1000 rows

---

### Requirements

- Java 8+
- Maven 3+
- JUnit 4

---

### Author

Shreyash Pandey
