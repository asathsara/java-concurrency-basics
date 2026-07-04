# Module 01 — What Is a Thread?

## The Mental Model

Your CPU executes instructions one at a time per core.
A **thread** is the smallest unit of work the OS can assign to a CPU core.

Think of it like a restaurant:

```
1 chef (1 thread)  → cook soup → make salad → grill steak  (sequential)
3 chefs (3 threads)→ all three happen at the same time      (concurrent)
```

Every Java program starts with exactly **one** thread automatically: the `main` thread.
Everything you've written in Java before this module ran on that single thread.

---

## Key Concepts

| Concept | What it means |
|---|---|
| `Thread` | An independent path of execution inside your program |
| `main` thread | The thread JVM creates automatically when you run `java MyClass` |
| `start()` | Tells the OS to schedule this thread — main does NOT wait |
| `run()` | ⚠️ Do NOT call this directly — it runs the task on the *current* thread, no new thread is created |
| `join()` | Blocks the calling thread until the target thread finishes |
| `isDaemon()` | Daemon threads are background workers that die automatically when the main thread exits |

---

## What Happens When You Call `start()` vs `run()`

```
secondThread.start()  →  OS creates a new thread, both run in parallel  ✅
secondThread.run()    →  No new thread! Task runs on the current thread  ❌
```

This is one of the most common beginner mistakes.

---

## The JVM's Hidden Threads

When you run any Java program, the JVM silently starts several background (daemon) threads:

```
[main               ]  priority=5   daemon=false  ← your code runs here
[Reference Handler  ]  priority=10  daemon=true   ← handles GC references
[Finalizer          ]  priority=8   daemon=true   ← runs finalizers before GC
[Signal Dispatcher  ]  priority=9   daemon=true   ← handles OS signals
[Common-Cleaner     ]  priority=8   daemon=true   ← cleans up resources
```

All of them have `daemon=true` except `main`.
When `main` finishes, all daemon threads are killed immediately — even mid-execution.

---

## Non-Determinism — The Heart of Concurrency

When you run the code, notice that **Step 3 often prints before Step 2**.

```
=== STEP 3: Main Thread Continues ===   ← printed by main
=== STEP 2: Inside the Second Thread === ← printed by secondThread
```

The OS decides which thread runs when. You have no control over ordering.
This is called **non-determinism** and it's the #1 source of concurrency bugs.

---

## How to Run

```bash
javac WhatIsAThread.java
java WhatIsAThread
```

Run it **multiple times** — notice Step 2 and Step 3 can swap order each run.

---

## Questions to Think About

1. What happens if you remove `secondThread.join()`? Try it.
2. What if you call `secondThread.run()` instead of `secondThread.start()`? Predict first, then try.
3. Can you create a thread whose name is `"worker-1"` instead of `"Thread-0"`?

---

## Next Module

**[02 — Creating Threads →](../02-creating-threads/README.md)**
Three ways to create threads in Java, and when to use each one.
