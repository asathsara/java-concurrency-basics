# Module 02 — Creating Threads

> **Series:** Java Concurrency Basics · ← [Module 01](../01-introduction/README.md) · [Module 03 →](../03-thread-lifecycle/README.md)

---

## Mental Model

Think of your Java program as a **restaurant kitchen**.

- The **main thread** is the head chef running the kitchen.
- Every time you create a new `Thread`, you hire an **extra cook**.
- The cook can be hired in different ways — a specialist chef you trained yourself (**extend Thread**), a freelancer following a written recipe (**Runnable**), or a quick verbal instruction scribbled on a sticky note (**lambda**).

The *task* (recipe) and the *worker* (Thread) are separate ideas. Keeping them separate is what makes Runnable the preferred approach.

---

## Key Concepts

| Concept | What it means |
|---|---|
| `Thread` | An independent path of execution inside a JVM process |
| `Runnable` | A functional interface representing a task (`void run()`) |
| `thread.start()` | Schedules the thread with the OS; **never call `run()` directly** |
| `thread.join()` | Blocks the calling thread until the target thread finishes |
| `Thread.sleep(ms)` | Pauses the *current* thread for at least `ms` milliseconds |
| `Thread.currentThread()` | Returns a reference to the currently executing thread |
| `threadId()` | A unique long ID assigned by the JVM (Java 19+) |
| Custom thread name | Passed as second arg: `new Thread(runnable, "MyName")` |

---

## The 3 Approaches

```
Approach 1 — Extend Thread
───────────────────────────
  ┌─────────────────┐
  │  class MyThread │  extends Thread
  │  ─────────────  │
  │  run() { ... }  │  ← task baked into the class
  └────────┬────────┘
           │ new MyThread("name").start()
           ▼
       [OS Thread]


Approach 2 — Implement Runnable
─────────────────────────────────
  ┌──────────────────┐        ┌──────────────┐
  │ class MyRunnable │        │    Thread    │
  │ ──────────────── │ ──────▶│  (new Thread │
  │  run() { task }  │        │  (task,name))│
  └──────────────────┘        └──────┬───────┘
        task (WHAT)                  │ start()
                                     ▼
                                 [OS Thread]


Approach 3 — Lambda (same as Approach 2, less code)
─────────────────────────────────────────────────────
  () -> { task }   ──▶   new Thread(lambda, "name").start()
```

---

## Comparison Table

| | Extend `Thread` | Implement `Runnable` | Lambda |
|---|---|---|---|
| **Boilerplate** | Medium (full class) | Medium (full class) | Minimal |
| **Inheritance slot used?** | ✅ Yes — class cannot extend anything else | ❌ No | ❌ No |
| **Task reusability** | ❌ Task tied to Thread | ✅ Task is a standalone object | ✅ Inline, reusable via variable |
| **Thread pools / Executors** | ❌ Doesn't fit | ✅ Submittable to `ExecutorService` | ✅ Submittable to `ExecutorService` |
| **Recommended?** | ❌ Rarely | ✅ Yes | ✅ Yes (preferred for short tasks) |

### Why Runnable beats extending Thread

Java enforces **single inheritance** — a class can only extend *one* parent.  
If your class extends `Thread`, it can never extend `Animal`, `Shape`, or anything else that matters to your domain.

```
// ❌ Impossible — Java won't allow two extends
class MyWorker extends Thread extends Animal { ... }

// ✅ Fine — implements as many interfaces as you like
class MyWorker extends Animal implements Runnable { ... }
```

Implementing `Runnable` keeps your class hierarchy free and cleanly separates *what to do* from *how to run it*.

---

## How to Run

```bash
# Navigate to the module folder
cd "D:\Java 24\java-concurrency-basics\02-creating-threads"

# Compile
javac CreatingThreads.java

# Run
java CreatingThreads
```

**Expected output (IDs will differ on your machine):**

```
=== Creating Threads — 3 Approaches ===

[Approach 1 - extend Thread]   name=ExtendThread-Worker    id=21
[Approach 2 - implement Runnable] name=RunnableImpl-Worker    id=22
[Approach 3 - lambda Runnable]    name=Lambda-Worker          id=23

=== All threads finished. Main thread: main ===
```

---

## What to Notice

| What to look at | Why it matters |
|---|---|
| Thread **names** match what you passed to the constructor | Custom names make debugging much easier |
| Thread **IDs** are distinct integers, higher than the main thread's | The JVM assigns IDs sequentially |
| Output appears **one line per approach** in order | Because `join()` makes main wait — without it, order would be random |
| The word `main` in the final line | `main()` itself runs on a thread called `"main"` |

---

## Think About

1. What happens if you call `t1.run()` instead of `t1.start()`? Which thread executes the body?

2. Remove all three `join()` calls and run again. What changes about the output order? Why?

3. If `MyThread` needs to extend `Animal` to model a worker animal in a simulation, which approach breaks — and which one still works?

---

## Next Module

👉 [Module 03 — Thread Lifecycle](../03-thread-lifecycle/README.md)  
See how a thread moves through states: NEW → RUNNABLE → BLOCKED → WAITING → TIMED_WAITING → TERMINATED.
