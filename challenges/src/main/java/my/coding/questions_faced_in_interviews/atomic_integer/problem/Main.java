package my.coding.questions_faced_in_interviews.atomic_integer.problem;

public class Main {
    int counter = 0;

    public synchronized void incrementCounter(){
        counter = counter+1;
    }
    public static void main(String[] args) throws InterruptedException {
        Main obj = new Main();
        MyThread t1 = new MyThread(obj);
        MyThread t2 = new MyThread(obj);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final count : " + obj.counter);
    }
}
/*
after running multiple times getting inconsistent output Final count : 199996 instead of 200000
Read counter
Add 1
Write back to memory


Thread T1 reads counter → 100
Thread T2 reads counter → 100
Thread T1 writes 101
Thread T2 writes 101   ❌ (T1’s update lost)

That's why we have to allow single thread at a time to increment method
even if you add volatile removing synchronized still wrong output

volatile is used to guarantee visibility, not atomicity.
👉 It ensures that when one thread updates a variable, other threads immediately see the latest value.

When should you use volatile?
✅ Use volatile when:
One thread writes
Other threads only read
No read-modify-write operations
Classic example: flag / signal, run while loop start or stop by two threads, boolean true false

Q. What is Atomicity?
An atomic operation cannot be interrupted or observed in a half-done state by another thread.

counter++ actually does 3 steps:
Read counter
Add 1
Write back
Two threads can interleave → lost updates.

Atomic version (YES atomic ✅)

AtomicInteger counter = new AtomicInteger();
counter.incrementAndGet();   // atomic
Or:
public synchronized void increment() {
    counter++;
}
Both ensure only one thread updates at a time.

Atomicity	Operation happens as one unit
Visibility	Other threads see latest value

volatile → visibility only ❌ atomicity
synchronized / AtomicInteger → both visibility + atomicity ✅

AtomicInteger allows all threads at the same time, but only one update succeeds per value

how AtomicInteger works internally without locking

/*
It mainly works on compareAndSwap(expected, newValue)
Initial value:
counter = 10


Thread T1:
- reads counter → expected = 10
- calculates new = 11
- tries CAS(expected=10, new=11)

Thread T2 (at same time):
- reads counter → expected = 10
- calculates new = 11
- tries CAS(expected=10, new=11)

CPU execution order:
- T1 executes first
- current value = 10
- expected = 10 → MATCH
- update counter to 11
- T1 SUCCESS

Now T2 runs:
- current value = 11
- expected = 10 → NOT MATCH
- CAS FAILS
- NO LOCK, NO WAIT

T2 retries:
- reads counter again → expected = 11
- calculates new = 12
- tries CAS(expected=11, new=12)
- MATCH → SUCCESS

Final result:
counter = 12

Key points to remember:
- expected = value thread last saw
- new = value thread wants to set
- CAS updates ONLY if current == expected
- multiple threads run together
- only one update succeeds per value
- no lock, no blocking, only retry

*/
