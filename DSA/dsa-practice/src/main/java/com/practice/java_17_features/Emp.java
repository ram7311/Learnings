package com.practice.java_17_features;
/*
Record is a Immutable data carrier classes.
Automatically provides:
Constructor
Getters
equals(), hashCode(), toString()
*/

public record Emp(int id, String name, double sal) { // variables are final

    public static void main(String[] args) {
        Emp e1 = new Emp(101,"Raju",8080.99); // constructor
        System.out.println(e1);
        System.out.println(e1.id());// getter
    }
}
/*
❌ Where NOT to Use Records (Important)

    ❌ JPA / Hibernate Entities
    ❌ Objects needing setters
    ❌ Mutable domain models

✅ Where Records Are Used (Real-World)
    1️⃣ DTOs (MOST COMMON USE)
        Used to transfer data between layers.
        API Response

    2️⃣ REST API Request Objects
    3️⃣ Microservices Communication
    4️⃣ Configuration Holders
    6️⃣ Caching / Messaging --> Kafka / RabbitMQ messages.
*/
