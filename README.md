# Multithreaded Producer-Consumer Synchronization

A Java implementation of the classic **Producer-Consumer (Bounded-Buffer) problem**, demonstrating thread synchronization, mutual exclusion, and race condition prevention in concurrent programming.

## Overview
In multi-threaded environments, coordinating access to shared resources without causing deadlocks or data corruption is critical. This project simulates concurrent producer and consumer threads operating on a shared fixed-size buffer, ensuring thread-safe execution.

## Key Concepts & Mechanisms
* **Mutual Exclusion (`synchronized` / `Lock`):** Prevents simultaneous access to the critical section (shared buffer).
* **Thread Communication (`wait()` / `notifyAll()` or `BlockingQueue`):** Manages buffer states (`empty` and `full` slots) to synchronize thread execution without busy-waiting.
* **Deadlock & Race Condition Prevention:** Guarantees data integrity under concurrent read and write operations.

## Tech Stack
* **Language:** Java
* **Libraries:** Java Concurrency API (`java.lang.Thread`, `java.util.concurrent`)
* **Environment:** JDK (Java Development Kit)

## Getting Started

### Prerequisites
Ensure you have the Java Development Kit (JDK 8 or higher) installed on your machine.

### Compilation & Execution
1. Clone the repository:
   ```bash
   git clone [https://github.com/esmanurdemirer/multithreaded-producer-consumer.git](https://github.com/esmanurdemirer/multithreaded-producer-consumer.git)
   cd multithreaded-producer-consumer
