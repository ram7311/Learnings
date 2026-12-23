package com.practice.java_17_features;

public class SwitchCanReturnValue {
    public static void main(String[] args) {

        String d = "MON";


        // Switch Expressions
        int day = switch (d) { // Can return values.
            case "MON" -> 1;
            case "TUE" -> 2;
            default -> 0;
        };
        System.out.println(day);


        // Text Blocks: no \n required for multiline string ,""" """ can be used.
        String json = """
        {
          "name": "Java",
          "version": 17
        }
        """;
        System.out.println(json);
/*

🧠 5. JVM & Performance Improvements
    Faster startup
    Better memory management
    Improved garbage collectors:
    G1 (default)
    ZGC (production ready)

✅ Interview Answer: G1 GC & ZGC (Java 17 / 21)
        Recent Java versions focus on faster startup, better memory management, and improved garbage collectors. G1 is the default GC for balanced performance, and ZGC is designed for ultra-low latency.
    🔹 G1 GC (Default) Garbage First Garbage Collector
        G1 stands for Garbage First. It is the default garbage collector. It divides the heap into regions and prioritizes collecting regions with the most garbage, giving predictable pause times.
    🔹 ZGC (Production Ready) Z Garbage Collector
        ZGC is a low-latency garbage collector designed for large heaps. It keeps pause times extremely low, usually under a few milliseconds, even with very large memory.

*/

    }
}
