package com.practice.creationalpatterns.singleton;

// 4. Double Locking Singleton
public class DBConnectionDoubleLocking {

    private static DBConnectionDoubleLocking instance = null;

    private DBConnectionDoubleLocking(){}


    public static DBConnectionDoubleLocking getInstance(){

        if(instance == null){
            synchronized (DBConnectionDoubleLocking.class) {
                instance = new DBConnectionDoubleLocking();
            }
        }
        return instance;
    }

}
