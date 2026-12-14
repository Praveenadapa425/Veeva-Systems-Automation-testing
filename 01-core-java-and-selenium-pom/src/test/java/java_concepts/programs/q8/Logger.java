package java_concepts.programs.q8;


import java_concepts.DesignPatterns.singleton.LazyWithDoubleChecked;

import java.util.ArrayList;
import java.util.List;

public class Logger {
    private static volatile Logger instance;
    static List<String> logs;
    private Logger(){}


    public static Logger getLogs(){

        if(instance == null){
            synchronized (Logger.class){
                if(instance == null){
                    logs = new ArrayList<>();
                    return new Logger();
                }
            }
        }
        return instance;
    }
    public void log(String message) {
        logs.add(message);
    }
    public int getLogCount(){
        return logs.size();
    }
}
