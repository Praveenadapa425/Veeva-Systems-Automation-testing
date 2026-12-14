package java_concepts.programs.q8;

public class Main {
    public static void main(String[] args) {
        Logger[] arrLogs =new Logger[] {Logger.getLogs(),Logger.getLogs() , Logger.getLogs(),Logger.getLogs(),Logger.getLogs()};

        arrLogs[0].log("hello all");

        for(Logger log :arrLogs){
            System.out.println(log.getLogCount());
        }




    }
}
