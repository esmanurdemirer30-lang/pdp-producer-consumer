#  Producer-Consumer Concurrency Benchmark

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Concurrency](https://img.shields.io/badge/Focus-Multithreading%20%26%20Synchronization-blueviolet?style=flat-square)
![Benchmark](https://img.shields.io/badge/Workload-100K%20Items%20CPU--Bound-orange?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)

A Java performance benchmark comparing **Sequential Execution** against three classic Concurrent Synchronization Mechanisms (`synchronized`, `ReentrantLock`, and `Semaphore`) on the Producer-Consumer (Bounded-Buffer) problem.

A Java performance benchmark comparing **Sequential Execution** against three classic **Concurrent Synchronization Mechanisms** (`synchronized`, `ReentrantLock`, and `Semaphore`) on the **Producer-Consumer (Bounded-Buffer) problem**.

## Overview
Coordinating access to a shared fixed-size buffer without causing deadlocks or race conditions is a core challenge in concurrent programming. This project processes **100,000 items** with simulated CPU workload (`Math.sin` / `Math.cos`) across a buffer of capacity **10**, measuring and comparing execution times (in milliseconds) across different synchronization strategies.

## Synchronization Approaches Implemented
1. **Sequential Execution (Baseline):** Single-threaded execution without concurrency overhead.
2. **Intrinsic Locks (`synchronized`):** Uses Java's built-in monitor locks with `wait()` and `notifyAll()`.
3. **Explicit Locks (`ReentrantLock`):** Uses `ReentrantLock` paired with separate `notEmpty` and `notFull` `Condition` variables to reduce unnecessary thread wake-ups.
4. **Counting Semaphores (`Semaphore`):** Coordinates `emptySlots` and `fullSlots` alongside a binary `mutex` semaphore for critical section protection.

## Tech Stack
* **Language:** Java (JDK 8+)
* **Packages:** `java.util.concurrent` (`Semaphore`, `ReentrantLock`, `Condition`)

## Getting Started

### Compilation & Execution
1. Clone the repository:
   ```bash
   git clone [https://github.com/esmanurdemirer/multithreaded-producer-consumer.git](https://github.com/esmanurdemirer/multithreaded-producer-consumer.git)
   cd multithreaded-producer-consumer
