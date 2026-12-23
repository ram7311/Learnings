package com.practice.java_17_features;
/*
✅ Sealed Classes
    ❌ Pain WITHOUT Sealed Classes (Old Java)
    Problem 1: Anyone can extend your class

    Benefits:
    will have good design control
    Compile-time safety
    Restrict which classes can extend a class
    Make designs closed & safe
    Help compiler catch missing cases
    Sealed classes give controlled inheritance and safer domain modeling.
*/

sealed class Shape permits Circle, Rectangle { // its sealed class so only Circle, Rectangle can be children

}
final class Circle extends Shape{ // children must be final to make they are only children there won't be any grand children

}
final class Rectangle extends Shape{

}