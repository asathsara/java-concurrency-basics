# Lab 3 - Java Threads

Small notes and runnable examples based on the practical session.

## Main ideas

- `start()` creates a new thread; `run()` is only a normal method call.
- `sleep()` pauses the current thread.
- `join()` makes one thread wait for another to finish.
- A thread can be created by extending `Thread` or implementing `Runnable`.
- `synchronized` protects shared data from being used by two threads at once.
- A thread pool reuses a fixed number of worker threads.

## Run an example

```powershell
javac CreatingThreads.java
java CreatingThreads
```

Compile and run the other `.java` files in the same way.

## Thread life cycle

`NEW -> RUNNABLE -> (WAITING / TIMED_WAITING / BLOCKED) -> TERMINATED`

The exact print order can change because the operating system schedules threads.
