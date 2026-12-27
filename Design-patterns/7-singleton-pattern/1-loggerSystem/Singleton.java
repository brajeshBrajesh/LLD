class Logger{
    static  Logger logger;
    private Logger(){

    }
    public static synchronized Logger makeLogger(){
        if(logger == null){
            logger = new Logger();
            return logger;
        }
        return logger;
    }
    public void log(String msg){
        System.out.println("Logging "+ msg);
    }

}

public class Singleton{
    public static void main(String [] args){
        Logger logger1 = Logger.makeLogger();
        Logger logger2 = Logger.makeLogger();
        // logger.log("Log msf");
        if(logger1 == logger2){
            System.out.println("Both objects are same");
        }
    }
}