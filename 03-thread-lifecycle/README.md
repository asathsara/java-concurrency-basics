# Module 03 — Thread Lifecycle

> **Series:** Java Concurrency Basics · ← [Module 02](../02-creating-threads/README.md) · [Module 04 →](../04-race-conditions/README.md)

---

## Mental Model

Think of a thread as a **job applicant going through HR stages**:

| HR Stage | Thread State |
|---|---|
| Application submitted, not reviewed yet | `NEW` |
| Called in for interview / actively working | `RUNNABLE` |
| Waiting room — someone else is using the meeting room | `BLOCKED` |
| Waiting for a colleague to call back (indefinitely) | `WAITING` |
| Set a timer — "call me back in 5 minutes" | `TIMED_WAITING` |
| Left the building, job done | `TERMINATED` |

The JVM tracks exactly which stage every thread is in at every moment.

---

## Key Concepts

| Concept | What it means |
|---|---|
| `Thread.State` | An enum with 6 values representing lifecycle stages |
| `thread.getState()` | Returns the current `Thread.State` of a thread |
| `NEW` | Thread object created, `start()` not yet called |
| `RUNNABLE` | Thread is executing or ready to execute on a CPU core |
| `BLOCKED` | Thread is waiting to acquire a `synchronized` lock held by another thread |
| `WAITING` | Thread is waiting indefinitely (e.g. `join()`, `wait()` with no timeout) |
| `TIMED_WAITING` | Thread is waiting with a timeout (e.g. `sleep(ms)`, `join(ms)`) |
| `TERMINATED` | Thread's `run()` method has returned or thrown an exception |
| `synchronized` | Java keyword that lets only one thread execute a block at a time |
| `thread.join()` | Caller enters `WAITING` until the target thread reaches `TERMINATED` |

---

## State Machine Diagram

```
                        ┌─────────────┐
                        │     NEW     │  ← new Thread(...)
                        └──────┬──────┘
                               │ start()
                               ▼
                        ┌─────────────┐
                ┌──────▶│  RUNNABLE   │◀─────────────────────┐
                │       └──────┬──────┘                      │
                │              │                             │
         timeout/              │                             │
         notify/               ├──── synchronized ──────▶ ┌──────────┐
         interrupt             │     lock contention       │ BLOCKED  │
                │              │                           └──────────┘
                │              │                             (lock acquired)
                │              │
          ┌─────┴──────┐       ├──── Object.wait() ──────▶ ┌─────────┐
          │   TIMED_   │       │     join() no timeout     │ WAITING │
          │  WAITING   │       │                           └─────────┘
          └────────────┘       │                           (notify/join done)
           sleep(ms)           │
           join(ms)            ▼
           wait(ms)     ┌─────────────┐
                        │ TERMINATED  │  ← run() returns / throws
                        └─────────────┘
```

### Transitions at a glance

| From | To | Trigger |
|---|---|---|
| `NEW` | `RUNNABLE` | `thread.start()` |
| `RUNNABLE` | `TIMED_WAITING` | `Thread.sleep(ms)` / `join(timeout)` |
| `RUNNABLE` | `WAITING` | `object.wait()` / `thread.join()` |
| `RUNNABLE` | `BLOCKED` | Trying to enter a `synchronized` block held by another thread |
| `TIMED_WAITING` | `RUNNABLE` | Timeout expires / `interrupt()` |
| `WAITING` | `RUNNABLE` | `object.notify()` / target thread finishes |
| `BLOCKED` | `RUNNABLE` | Lock released by holder |
| `RUNNABLE` | `TERMINATED` | `run()` completes normally or throws |

---

## How to Run

```bash
# Navigate to the module folder
cd "D:\Java 24\java-concurrency-basics\03-thread-lifecycle"

# Compile
javac ThreadLifecycle.java

# Run
java ThreadLifecycle
```

**Expected output (approximate — timing can vary):**

```
=== Thread Lifecycle — All 6 States ===

After new Thread():    state = NEW
Before start():        state = NEW
Shortly after start(): state = RUNNABLE
While sleeping:        state = TIMED_WAITING
  [observed] entering TIMED_WAITING (sleep 400ms)…
Joiner after join():   state = WAITING
  [lockHolder] holds LOCK, sleeping 500ms…
Blocker waiting for lock: state = BLOCKED
  [lockHolder] releasing LOCK
  [blocker] acquired LOCK
  [observed] woke up from sleep
After observed.join(): state = TERMINATED
After joiner.join():   state = TERMINATED

=== Lifecycle demo complete. Main: main ===
```

---

## What to Notice

| Output line | What it proves |
|---|---|
| `state = NEW` (before `start()`) | Thread object exists but has no OS thread yet |
| `state = RUNNABLE` shortly after `start()` | OS has accepted the thread; it's competing for CPU |
| `state = TIMED_WAITING` while sleeping | `sleep()` releases the CPU but holds a timer |
| `state = WAITING` for the joiner thread | `join()` with no timeout = indefinite wait |
| `state = BLOCKED` for the blocker thread | Another thread owns the `synchronized(LOCK)` |
| `state = TERMINATED` after `join()` | `run()` has fully returned; the thread is gone |

> **Tip:** The exact order of lines printed by the observed/lock threads can vary across runs — that's normal concurrency.

---

## Think About

1. Can a thread go from `TERMINATED` back to `RUNNABLE`? What happens if you call `start()` a second time on the same thread?

2. What is the difference between `WAITING` and `BLOCKED`? Both appear to be "stuck" — why does Java track them separately?

3. If a thread in `TIMED_WAITING` is interrupted via `thread.interrupt()`, what state does it move to, and what exception is thrown?

---

## Next Module

👉 [Module 04 — Race Conditions](../04-race-conditions/README.md)  
See what happens when multiple `RUNNABLE` threads share data without coordination.
