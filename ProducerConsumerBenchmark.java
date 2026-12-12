import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ProducerConsumerBenchmark {
    private static final int ITEM_COUNT = 100_000;
    private static final int BUFFER_CAPACITY = 10;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("====== PRODUCER-CONSUMER CONCURRENCY BENCHMARK ======\n");

        // 1. Sequential Execution
        long startSeq = System.currentTimeMillis();
        runSequential();
        long durationSeq = System.currentTimeMillis() - startSeq;
        System.out.println("1) Sequential Execution Time:               " + durationSeq + " ms");

        // 2. Concurrent Execution using 'synchronized'
        SynchronizedBuffer syncBuffer = new SynchronizedBuffer(BUFFER_CAPACITY);
        long startSync = System.currentTimeMillis();
        runConcurrent(syncBuffer);
        long durationSync = System.currentTimeMillis() - startSync;
        System.out.println("2) Concurrent (synchronized) Time:          " + durationSync + " ms");

        // 3. Concurrent Execution using 'ReentrantLock'
        LockBuffer lockBuffer = new LockBuffer(BUFFER_CAPACITY);
        long startLock = System.currentTimeMillis();
        runConcurrent(lockBuffer);
        long durationLock = System.currentTimeMillis() - startLock;
        System.out.println("3) Concurrent (ReentrantLock) Time:         " + durationLock + " ms");

        // 4. Concurrent Execution using 'Semaphore'
        SemaphoreBuffer semBuffer = new SemaphoreBuffer(BUFFER_CAPACITY);
        long startSem = System.currentTimeMillis();
        runConcurrent(semBuffer);
        long durationSem = System.currentTimeMillis() - startSem;
        System.out.println("4) Concurrent (Semaphore) Time:             " + durationSem + " ms\n");
    }

    private static void runSequential() {
        Queue<Integer> tempQueue = new LinkedList<>();
        for (int i = 0; i < ITEM_COUNT; i++) {
            double workload = Math.sin(i) * Math.cos(i);
            tempQueue.add(i);
        }
        for (int i = 0; i < ITEM_COUNT; i++) {
            double workload = Math.sin(i) * Math.cos(i);
            tempQueue.poll();
        }
    }

    private static void runConcurrent(Buffer buffer) throws InterruptedException {
        Thread producer = new Thread(() -> {
            try {
                for (int i = 0; i < ITEM_COUNT; i++) {
                    double workload = Math.sin(i) * Math.cos(i);
                    buffer.produce(i);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 0; i < ITEM_COUNT; i++) {
                    double workload = Math.sin(i) * Math.cos(i);
                    buffer.consume();
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
    }
}

// Common Bounded-Buffer Interface
interface Buffer {
    void produce(int value) throws InterruptedException;
    int consume() throws InterruptedException;
}

// Approach 1: Intrinsic Lock (synchronized)
class SynchronizedBuffer implements Buffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity;

    public SynchronizedBuffer(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public synchronized void produce(int value) throws InterruptedException {
        while (queue.size() == capacity) {
            wait();
        }
        queue.add(value);
        notifyAll();
    }

    @Override
    public synchronized int consume() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        int value = queue.poll();
        notifyAll();
        return value;
    }
}

// Approach 2: Explicit Lock (ReentrantLock & Condition Variables)
class LockBuffer implements Buffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity;
    private final Lock lock = new ReentrantLock();
    private final Condition notEmpty = lock.newCondition();
    private final Condition notFull = lock.newCondition();

    public LockBuffer(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public void produce(int value) throws InterruptedException {
        lock.lock();
        try {
            while (queue.size() == capacity) {
                notFull.await();
            }
            queue.add(value);
            notEmpty.signal();
        } finally {
            lock.unlock();
        }
    }

    @Override
    public int consume() throws InterruptedException {
        lock.lock();
        try {
            while (queue.isEmpty()) {
                notEmpty.await();
            }
            int value = queue.poll();
            notFull.signal();
            return value;
        } finally {
            lock.unlock();
        }
    }
}

// Approach 3: Counting Semaphores & Binary Mutex
class SemaphoreBuffer implements Buffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final Semaphore emptySlots;
    private final Semaphore fullSlots;
    private final Semaphore mutex = new Semaphore(1);

    public SemaphoreBuffer(int capacity) {
        this.emptySlots = new Semaphore(capacity);
        this.fullSlots = new Semaphore(0);
    }

    @Override
    public void produce(int value) throws InterruptedException {
        emptySlots.acquire();
        mutex.acquire();
        try {
            queue.add(value);
        } finally {
            mutex.release();
            fullSlots.release();
        }
    }

    @Override
    public int consume() throws InterruptedException {
        fullSlots.acquire();
        mutex.acquire();
        try {
            return queue.poll();
        } finally {
            mutex.release();
            emptySlots.release();
        }
    }
}
