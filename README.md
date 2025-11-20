# 📘 Build Challenge – Complete Solution  

This repository contains solutions for **Assignment 1 (Producer–Consumer concurrency)** and **Assignment 2 (CSV Data Analysis with Streams)** implemented in **Java 17** using **Maven**.

Both assignments follow industry best practices in:  
- Clean code structure  
- Thread synchronization  
- Functional programming  
- Java Streams  
- Unit testing (JUnit 5)  
- Clear documentation  

---

# 🧰 1. Prerequisites & Dependency Checks

Before running the assignments, ensure the following tools are installed:

---

## ✔️ Java 17 or higher

Check:

```bash
java -version
```

If not installed:  
👉 https://adoptium.net/temurin/releases/

---

## ✔️ Maven 3.8+

Check:

```bash
mvn -version
```

If not installed:  
👉 https://maven.apache.org/install.html

---

## ✔️ Git

Check:

```bash
git --version
```

Install if needed:  
https://git-scm.com/downloads

---

# 📦 2. Clone This Repository

Clone using HTTPS:

```bash
git clone https://github.com/varshithams/takehome-assignment.git
cd takehome-assignment
```

---

# 📂 3. Repository Structure

```
takehome-assignment/
│
├── assignment1/
│   └── producer-consumer/
│
├── assignment2/
│   └── sales-data-analysis/
│
└── README.md
```

---

# 🧵 4. Assignment 1 – Producer–Consumer Pattern

### Folder:
```
assignment1/producer-consumer
```

### ▶️ Run Assignment 1

```bash
cd assignment1/producer-consumer
mvn compile
java -cp target/classes com.varshitha.build.assignment1.App
```

### 🧪 Run Tests

```bash
mvn test
```

---

# 📊 5. Assignment 2 – Sales Data Analysis Using Java Streams

### Folder:
```
assignment2/sales-data-analysis
```

### ▶️ Run Assignment 2

```bash
cd assignment2/sales-data-analysis
mvn compile
java -cp target/classes com.varshitha.build.assignment2.App
```

### 🧪 Run Tests

```bash
mvn test
```

---

# 📜 6. Dataset

Generated at:

```
assignment2/sales-data-analysis/data/sales.csv
```

To regenerate:

```bash
cd assignment2/sales-data-analysis
mvn compile
java -cp target/classes com.varshitha.build.assignment2.DataGenerator
```

---

# 🏗️ 7. High-Level Design Summary

## Assignment 1 (Producer–Consumer)
- Custom **BoundedBlockingQueue**
- Uses `wait()` / `notifyAll()`
- Thread-safe queue operations
- Poison-pill termination
- Clean separation of producer, consumer, queue

## Assignment 2 (Streams + Functional Programming)
- Immutable `SalesRecord` model
- `CsvReaderService` for parsing
- `SalesAnalysisService` for analytics
- Uses Streams:
  - grouping
  - aggregation
  - averaging
  - max/min reduction
- JUnit 5 test coverage

---

# 🖨️ 8. Sample Output

```
Assignment1 Sample Output:

(base) varshithasuresh@Varshithas-MacBook-Air producer-consumer % java -cp target/classes com.varshitha.build.assignment1.App
Source container:      [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
Destination container: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]

```

```

Assignment2 Sample Output:

(base) varshithasuresh@Varshithas-MacBook-Air sales-data-analysis % java -cp target/classes com.varshitha.build.assignment2.App
Loaded 200 sales records.
--------------------------------------------------
Total revenue: 298366.64

Revenue by region:
  West   : 80379.55
  South  : 90431.72
  North  : 48402.62
  East   : 79152.75

Quantity sold by product:
  Headphones : 136
  Laptop     : 130
  Monitor    : 158
  Mouse      : 212
  Chair      : 156
  Keyboard   : 23
  Desk       : 108
  Webcam     : 138

Daily revenue (first 10 days shown):
  2024-01-01 : 2899.58
  2024-01-02 : 3699.69
  2024-01-03 : 3607.05
  2024-01-04 : 6022.84
  2024-01-05 : 5197.13
  2024-01-07 : 4654.90
  2024-01-08 : 2677.95
  2024-01-09 : 1076.18
  2024-01-10 : 16760.66
  2024-01-11 : 84.45

Average unit price per product:
  Headphones : 65.42
  Laptop     : 1225.29
  Monitor    : 275.19
  Mouse      : 64.01
  Chair      : 179.39
  Keyboard   : 76.84
  Desk       : 321.46
  Webcam     : 70.86

Highest revenue single sale:
  SalesRecord{date=2024-01-13, region='South', category='Peripherals', product='Laptop', quantity=10, unitPrice=1222.14, salesperson='Charlie'}

```

---

# 🎉 End of README

