package com.practice.creationalpatterns.singleton;

// 2. Lazy Initialization Singleton
public class DBConnectionLazy {

    private static DBConnectionLazy instance = null;

    private DBConnectionLazy(){}


    public static DBConnectionLazy getInstance(){
        if(instance == null){
            instance = new DBConnectionLazy();
        }
        return instance;
    }

}
