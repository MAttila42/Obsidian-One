# Concurrency Exam Study Guide (English)

- **How to use this**: skim the overview, then follow the study plan. Code references point to folders in this repo (all under `conc/zh`).

## 1) Study Plan (fast path)

- Pass 1 (90–120 min): read `labs-hu.html` tasks; run/skim code in `Week03_*`, `Lab04`, `Lab05`, `Lab06`, `Lab07`, `Lab08`, `Lab09`, `Lab10`, `Week08_ConcurrentHashMap`, `Week09_BlockingQueue_Pipeline`, `Week10_wait_notify_BarberShop`, `Week13_Lock`.
- Pass 2 (120–180 min): implement or mentally execute the TODO spots: `Lab03/ThreadCraft.java`, `Lab04/Counter.java` + `Main.java`, `Lab06/*`, `Lab07/*`, `Lab08/pre/BarberShop.java`, `Week08_ConcurrentHashMap/MeetingCalendar.java` (notice missing synchronization on `HashMap`), `Week09_BlockingQueue_Pipeline` pipelines.
- Pass 3 (60–90 min): practice explaining aloud: thread creation options, synchronization patterns, deadlock avoidance, executor usage, blocking queues, wait/notify vs. locks, latches/barriers, atomic variables.
- Mock exam: solve one of `mintazh_TicketSale/TicketSaleSimulator.java`, `skeleton/*`, or `Witcher_full_solution` (read-only reference) under timed conditions.

## 2) Core Concepts (what to recall)

- Thread creation variants: subclass `Thread`, implement `Runnable`, anonymous classes, lambdas, passing `ThreadGroup`, naming threads; difference between `start()` vs. `run()`.
- Coordination: `join`, `sleep`, interruption protocol (set interrupt flag, check with `isInterrupted`, handle `InterruptedException`).
- Mutual exclusion: `synchronized` blocks/methods; intrinsic lock per object; visibility via happens-before.
- Data races vs. race conditions: atomicity vs. ordering; use `volatile` for visibility-only; use locks/atomics for compound actions.
- Deadlock: four Coffman conditions; avoid via lock ordering, try-lock + backoff, lock splitting, timeouts.
- Wait/notify: call inside `synchronized(lock)`; use condition predicate + `while`; `notifyAll` vs `notify`; spurious wakeups.
- Executors: fixed/cached thread pools, task submission, graceful shutdown (`shutdown`, `awaitTermination`, `shutdownNow`).
- Concurrent collections: `Collections.synchronizedMap`, `ConcurrentHashMap`, `BlockingQueue` variants; iterators’ weak consistency; composite operations still need external locks.
- Atomics: `AtomicInteger/Boolean`, CAS loop; when they simplify counters/flags.
- Latches/barriers: `CountDownLatch` (one-shot), `CyclicBarrier` (reusable), `Phaser` (phased); semantics and typical patterns.
- Performance: Amdahl’s law $S = \frac{1}{(1-p)+\frac{p}{n}}$; overheads (context switches, contention, false sharing); measure with `System.nanoTime`.

## 3) Folder-to-topic map (with quick takeaways)

- `Week03_CreatingThreads`: basic thread creation, join/sleep/interruption examples (`DemoBasicThreading`, `JoinSleepSynchronizedExample`, `LifecycleInterruptExample`).
- `Lab03/ThreadCraft.java` + `Week03_MinerBuilderSimulation`: start miners/builders/logging threads; demonstrate sleeping helper and termination condition; highlight need for synchronization in shared `Resources`.
- `Lab04` (`Counter.java`, `Main.java`): race on a shared counter; fix via `synchronized` or `AtomicInteger`.
- `Lab05/Bank.java`: minimal synchronized accumulator; illustrates intrinsic lock per instance.
- `Lab06` (`Broker`, `PrinterThread`, `Stock`, `MeetingCalendar`): uses `ExecutorService` + `Collections.synchronizedMap`; show shutdown/awaitTermination pattern.
- `Lab07` (`Restaurant`, `Chef`, `Waiter`): producer/consumer via `ArrayBlockingQueue`, stop flag via `AtomicBoolean`.
- `Lab08` (`pre/BarberShop.java`, `solution/BarberShop.java`): classic sleeping barber; compare wait/notify solution with blocking-queue style.
- `Lab09` (`Philosophers.java`, `ProducerConsumer.java`): dining philosophers (deadlock/ordering), producer-consumer exercises.
- `Lab10` (`CountDownLatchMain.java`, `MyCountDownLatch.java`, `ReadersWriters.java`, `DaemonThreads.java`): custom latch, reader-writer problem, daemon threads semantics.
- `Week08_ConcurrentHashMap/MeetingCalendar.java`: intentionally unsynchronized `HashMap`; discuss race issues and fix via `ConcurrentHashMap` or coarse lock.
- `Week09_BlockingQueue_Pipeline`: staged pipeline examples with `BlockingQueue` handoff.
- `Week10_wait_notify_BarberShop`: another wait/notify barber implementation.
- `Week11_sample_exam_AuctionHouse`: exam-style auction simulation; identify shared state and locking strategy.
- `Week13_Lock`: explicit `Lock`/`ReentrantLock` usage; prime pipeline examples, GUI form.
- `Fractal Trees/`: earlier graphics assignment (less relevant to concurrency).
- `mintazh_TicketSale`, `skeleton`, `Witcher_full_solution`: practice/exam references; `Witcher` provides a full solved simulation to study structure/testing approach.

## 4) Patterns to be able to write on the whiteboard

- Safe counter increment: `synchronized` vs `AtomicInteger.incrementAndGet()`.
- Producer-consumer with `BlockingQueue`: blocking `put`/`take`, poison pill for shutdown.
- Wait/notify template:

```java
synchronized (lock) {
    while (!condition) {
        lock.wait();
    }
    // do work
    lock.notifyAll();
}
```

- Executor lifecycle:

```java
ExecutorService pool = Executors.newFixedThreadPool(k);
try { pool.submit(task); /* ... */ }
finally {
    pool.shutdown();
    pool.awaitTermination(5, TimeUnit.SECONDS);
}
```

- Deadlock avoidance: impose total lock order, or use `tryLock(timeout)` and retry.
- Reader-writer: outline with `ReadWriteLock` or with counters + monitor.
- Countdown latch: main waits on `latch.await()`, workers call `latch.countDown()` in `finally`.

## 5) Common pitfalls to mention in answers

- Calling `run()` instead of `start()` — no new thread.
- Accessing shared collections without synchronization (`MeetingCalendar` example) — lost updates, `ConcurrentModificationException`.
- Using `sleep` for coordination instead of proper signals; forgetting to handle `InterruptedException` properly.
- Forgetting `while` around `wait` (spurious wakeups, lost signals).
- Composite operations on synchronized wrappers without external locking.
- Not shutting down executors; assuming tasks finish when `main` exits.

## 6) Mini checklists before you code solutions

- Identify shared mutable state; pick synchronization primitive (intrinsic lock, lock, atomic, blocking queue, latch/barrier).
- Define thread lifecycle (start, stop condition, interruption policy).
- Define ownership/lock ordering for multiple locks.
- Plan shutdown for executors/threads (flags, poison pills, interrupts).
- Add logging/probes for timing demos (`System.nanoTime`, counters).

## 7) What to practice quickly

- Implement missing TODOs in `Lab03/ThreadCraft` with miners/builders/logging threads and a sleep helper.
- Refactor `Lab04` counter to be thread-safe and measure with/without synchronization.
- Replace `HashMap` with `ConcurrentHashMap` in `MeetingCalendar`, or guard with `synchronized`.
- Write a blocking-queue pipeline (`Week09_BlockingQueue_Pipeline`) and a wait/notify variant; compare.
- Derive a deadlock-free dining philosophers solution (odd-even fork ordering or `tryLock`).

## 8) Theory nuggets you can drop in answers

- Happens-before rules: lock acquire-release, volatile write-read, thread start/join, interrupt/handling, executor task submission-completion.
- Fairness vs. throughput: fair locks/queues reduce starvation risk, may lower throughput.
- Liveness properties: deadlock, livelock, starvation; progress via ordering, backoff, timeouts.
- Safety vs. liveness vs. performance: state which one your choice optimizes.

## 9) Exam tactics

- Always state the shared resources and chosen synchronization primitive first.
- For wait/notify, write the condition predicate and loop explicitly.
- For executors, show shutdown sequence. For custom monitors, show lock object.
- Mention how you would test: run with higher thread counts, add random sleeps, use `-ea`, and check invariants.

Good luck—focus on clarity, correct primitives, and explicit shutdown/ordering.
