package com.practice.creationalpatterns.singleton;

// 3. Thread Safe Singleton
public class DBConnectionThreadSafe {
    private static DBConnectionThreadSafe instance = null;

    private DBConnectionThreadSafe(){}


    public static synchronized DBConnectionThreadSafe getInstance(){
        if(instance == null){
            instance = new DBConnectionThreadSafe();
        }
        return instance;
    }


}
