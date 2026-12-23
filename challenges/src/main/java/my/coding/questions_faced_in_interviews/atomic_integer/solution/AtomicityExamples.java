package my.coding.questions_faced_in_interviews.atomic_integer.solution;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicityExamples {

    // -----------------------------
    // Example 1: NOT Atomic
    // -----------------------------
    static int counter1 = 0;

    static void nonAtomicIncrement() {
        counter1++;
        // step 1: read counter1
        // step 2: add 1
        // step 3: write back
        // ❌ another thread can interfere
    }

    // -----------------------------
    // Example 2: Atomic using synchronized
    // -----------------------------
    static int counter2 = 0;

    static synchronized void synchronizedIncrement() {
        counter2++;
        // ✅ only one thread allowed
        // read + modify + write is protected
        // atomic operation
    }

    // -----------------------------
    // Example 3: Atomic using AtomicInteger
    // -----------------------------
    static AtomicInteger counter3 = new AtomicInteger(0);

    static void atomicIntegerIncrement() {
        counter3.incrementAndGet();
        // ✅ read + increment + write
        // happens as ONE operation
        // lock-free and thread-safe
    }

    // -----------------------------
    // Example 4: volatile (NOT atomic)
    // -----------------------------
    static volatile int counter4 = 0;

    static void volatileIncrement() {
        counter4++;
        // ❌ visibility is guaranteed
        // ❌ atomicity is NOT guaranteed
        // still read-modify-write
    }

    public static void main(String[] args) {

        nonAtomicIncrement();
        synchronizedIncrement();
        atomicIntegerIncrement();
        volatileIncrement();

    }
}
/*
Atomicity Summary (Save this):

1. counter++            -> NOT atomic
2. synchronized method  -> atomic + visibility
3. AtomicInteger        -> atomic + visibility (lock-free)
4. volatile             -> visibility only, NOT atomic
*/
