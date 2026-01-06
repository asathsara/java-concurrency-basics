# Java Singleton Patterns – From Basics to Enum



Goal:

* Understand **why Singleton exists**
* See **how it breaks with multiple threads**
* Learn **how Java fixes it step by step**
* Finally understand **Double-Checked Locking, volatile, and Enum Singleton**

No shortcuts. No magic. Just logic.

---

## 1. What Is a Normal Class?

By default, Java allows creating **multiple objects** of a class.

```java
Car c1 = new Car();
Car c2 = new Car();
```

This is fine most of the time.

---

## 2. What Is a Singleton?

A **Singleton** is a class that allows **only ONE instance** for the entire application.

Why we need it:

* Logger (one log writer)
* Configuration (single source of truth)
* Cache or shared resources

Rule:

> No matter how many times you ask, you always get the same object.

---

## 3. Basic Singleton (Single-Thread World)

```java
class Singleton {
    private static Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

This works **only if one thread exists**.

---

## 4. Why Singleton Breaks with Multiple Threads

In real applications:

* Web servers
* Mobile apps
* Backend services

👉 Multiple threads can call `getInstance()` **at the same time**.

Problem:

* `if (instance == null)` is **not atomic**
* Two threads can pass the check
* Two objects get created

Result:

> Singleton rule is broken ❌

This is called a **race condition**.

---

## 5. First Fix: synchronized

To prevent multiple threads entering the critical section:

```java
public static synchronized Singleton getInstance() {
    if (instance == null) {
        instance = new Singleton();
    }
    return instance;
}
```

What this does:

* Only **one thread** can execute the method at a time

Status:

* ✅ Thread-safe
* ❌ Slow

Why slow?

* Method is locked **every time**, even after instance is created

---

## 6. Why We Need Optimization

After the object exists:

* Threads only read the reference
* Locking is unnecessary

So engineers ask:

> Can we lock **only when needed**?

---

## 7. Double-Checked Locking (DCL)

Idea:

* Check once **without lock** (fast)
* Lock only if needed
* Check again **inside lock** (safe)

```java
class Singleton {
    private static Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {                 // First check (no lock)
            synchronized (Singleton.class) {
                if (instance == null) {         // Second check (with lock)
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
```

Benefits:

* ✅ Thread-safe
* ✅ Fast after initialization

But...

---

## 8. Hidden JVM Problem: Object Creation Is Not Atomic

Creating an object is **not one step**.

Internally JVM does:

1. Allocate memory
2. Initialize object (constructor)
3. Assign reference

The JVM is allowed to reorder steps 2 and 3.

That means:

* Another thread may see a **non-null reference**
* But the object is **not fully constructed**

This leads to extremely hard-to-debug bugs.

---

## 9. Why volatile Is REQUIRED

`volatile` fixes two things:

1. **Visibility** – all threads see latest value
2. **Prevents instruction reordering**

Correct DCL implementation:

```java
class Singleton {
    private static volatile Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
```

Now the code is:

* ✅ Thread-safe
* ✅ High performance
* ✅ JVM-safe (Java 5+)

---

## 10. Enum Singleton (Best and Simplest)

Java provides a **built-in solution**:

```java
public enum Singleton {
    INSTANCE;
}
```

Why this is the best choice:

* JVM guarantees exactly one instance
* Thread-safe by default
* Serialization safe
* Reflection safe

No `synchronized`
No `volatile`
No complexity

---

## 11. Which Singleton Should I Use?

| Use Case             | Recommendation         |
| -------------------- | ---------------------- |
| Default choice       | Enum Singleton         |
| Lazy loading + clean | Bill Pugh Singleton    |
| Low-level control    | Double-Checked Locking |

---

## Final Takeaway

* Singleton is easy
* Thread safety is hard
* JVM behavior matters
* Enum Singleton exists so you can sleep peacefully 😄

---

> "Concurrency bugs don’t crash immediately. They wait until production."
