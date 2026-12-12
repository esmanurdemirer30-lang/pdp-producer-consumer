# Multithreaded Producer-Consumer Synchronization

An implementation of the classic **Producer-Consumer (Bounded-Buffer) problem**, demonstrating thread synchronization, mutual exclusion, and race condition prevention in concurrent programming.

## Overview
In multi-threaded environments, coordinating access to shared resources without causing deadlocks or data corruption is critical. This project simulates concurrent producer and consumer threads operating on a shared fixed-size buffer, ensuring thread-safe execution.

## Key Concepts & Mechanisms
* **Mutual Exclusion (Mutex):** Prevents simultaneous access to the critical section (shared buffer).
* **Semaphores & Condition Variables:** Manages buffer states (`empty` and `full` slots) to synchronize thread execution without busy-waiting.
* **Deadlock & Race Condition Prevention:** Guarantees data integrity under concurrent read and write operations.

## Tech Stack
* **Language:** C / C++
* **Libraries:** POSIX Threads (`pthread.h`), `semaphore.h`
* **Environment:** Linux / WSL (GCC Compiler)

## Getting Started

### Prerequisites
Ensure you have a standard C/C++ compiler installed (such as `gcc` or `g++`) with POSIX thread support.

### Compilation & Execution
1. Clone the repository:
   ```bash
   git clone [https://github.com/esmanurdemirer30-lang/multithreaded_producer_consumer.git](https://github.com/esmanurdemirer/multithreaded_producer_consumer.git)
   cd multithreaded_producer_consumer
