package com.practice.java_11_features;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Java11Features {
    public static void main(String[] args) throws IOException, InterruptedException {

        // added below methods in String class

        String s1 = "";
        System.out.println(s1.isBlank());

        //lines(): This method is to return a collection of strings that are divided by line terminators.
        String s2 = "Hi Ram\n How are you \n toe toe";
        List<String> s2List = s2.lines().toList();
        System.out.println(s2List);

        // repeat(n): Result is the concatenated string of original string repeated the number of times in the argument.

        String s3 = "Hello";
        System.out.println(s3.repeat(4));
        // strip to remove spaces at both leading and trailing
        String s4 = "    hello  ";
        System.out.println(s4.stripLeading());
        System.out.println(s4.stripTrailing());
        System.out.println(s4.strip());
/*
var in java11
---
(a, b) -> a + b
(Integer a, Integer b) -> a + b
2️⃣ ❌ The PROBLEM (Why var was introduced)
❌ You CANNOT add annotations to lambda parameters like this: (@NotNull a, @NotNull b) -> a + b   // ❌ Compile-time error

(@NotNull var a, @NotNull var b) -> a + b
✔ Clean
✔ Type inferred ( Java automatically figures out the data type for you, so you don’t have to write it.)
✔ Allows annotations

👉 THIS is the real reason var was added to lambdas

*/
        Path path = Paths.get("demo.txt");
        Files.writeString(path,"Hello demo dada");
        String readData = Files.readString(path);
        System.out.println("read data : "+readData);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://jsonplaceholder.typicode.com/todos/1"))
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("response : "+response.body());

    }
}