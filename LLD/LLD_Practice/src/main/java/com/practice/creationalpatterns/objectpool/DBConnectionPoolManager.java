package com.practice.creationalpatterns.objectpool;

import java.util.ArrayList;
import java.util.List;

public class DBConnectionPoolManager {

    private static DBConnectionPoolManager poolManager=null;
    List<DBConnection> freeConnections = new ArrayList<>();
    List<DBConnection> inUseConnections = new ArrayList<>();

    private DBConnectionPoolManager(){
        for (int i = 1; i <= 3 ; i++) {
            freeConnections.add(new DBConnection());
        }
    }

    public DBConnectionPoolManager getInstance(){
        if(poolManager == null){
            synchronized(DBConnectionPoolManager.class){
                if(poolManager == null){
                    poolManager = new DBConnectionPoolManager();
                }
            }
        }
        return poolManager;
    }

    public DBConnection getDBConnection(){
        if(freeConnections.isEmpty()){
            System.out.println("no connections are available");
            return null;
        }
        DBConnection connection = freeConnections.remove(freeConnections.size()-1);
        inUseConnections.add(connection);
        return connection;
    }

    public void releaseDBConnection(){
        DBConnection connection = inUseConnections.remove(inUseConnections.size()-1);
        freeConnections.add(connection);
    }
}