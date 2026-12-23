package com.practice.creationalpatterns.singleton;

// 1. Eager Initialization - Singleton
public class DBConnectionEager {

    private static  DBConnectionEager obj = new DBConnectionEager();

    private DBConnectionEager(){}

    public static DBConnectionEager getInstance(){
            return obj;
    }
}
