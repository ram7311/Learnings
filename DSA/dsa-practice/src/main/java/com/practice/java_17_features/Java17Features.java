package com.practice.java_17_features;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Java17Features {
    public static void main(String[] args) throws IOException, InterruptedException {
/*
✅ Sealed Classes
    ❌ Pain WITHOUT Sealed Classes (Old Java)
    Problem 1: Anyone can extend your class

    class Shape { }

    class Circle extends Shape { }
    class Rectangle extends Shape { }
    class Triangle extends Shape { }   // OK
    class RandomShape extends Shape { } // 😨 also OK

    No control over inheritance
    Anyone can create unwanted subclasses

*/

    }
}