# Java Concurrency Basics

Simple Java examples for learning threads and concurrency.

## Lessons

1. [What is a thread?](01-what-is-a-thread/README.md)
2. [Creating threads](02-creating-threads/README.md)
3. [Thread life cycle](03-thread-lifecycle/README.md)
4. [Thread examples](thread-examples/README.md)
5. [Double-checked singleton](double-checked-singleton/README.md)

## Run an example

Open an example folder, compile the Java file, and run its class:

```powershell
cd thread-examples
javac SleepAndJoin.java
java SleepAndJoin
```

## Important thread methods

| Method | Meaning |
| --- | --- |
| `start()` | Starts a new thread |
| `run()` | Contains the thread's task; calling it directly does not create a thread |
| `sleep(ms)` | Pauses the current thread |
| `join()` | Waits for another thread to finish |

Thread output order can change because the operating system schedules threads.
