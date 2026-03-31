
import java.util.ArrayList;

public class OS {

    private static Kernel kernel;
    static ArrayList<Object> list = new ArrayList<>();
    static Object returnval;
    static priority prior;
    //There are 2 enums that set up the current call.
    enum currentType {
        SwitchProcess,
        CreateProcess,
        Sleep,
        Exit,
        Open,
        Close,
        Read,
        Write,
        Seek,
        getPid,
        getPidByName,
        sendMessage,
        waitForMessage;

    }
    enum priority{
        Real_time,
        Interactive,
        Background;
    }
    static currentType currentCall; // the current call is used to tell us if we are creating or switching processes.
    /*
     *createProcess adds the process to the linked list and starts the process. it would then sleep the thread
     *if the kernel is still running and if it isn't we stop the kernel. we return the return value
     */
    public static int createProcess(UserLandProcess up) throws InterruptedException {
        return createProcess(up, priority.Interactive);
    }
    //I added the priority
    public static int createProcess(UserLandProcess up, priority priority) throws InterruptedException{
        currentCall = currentType.CreateProcess;
        prior = priority;
        list.clear();
        list.add(up);
        list.add(prior);
        
        kernel.start();
        if (kernel.getRunning() == null) {
            while (kernel.getRunning() == null) {

                Thread.sleep(10);
            }
        } else {
            kernel.getRunning().stop();
        }
        return (Integer) returnval;
    }
    /*
    *in switchProcess, we clear and set the current call to switch process. we then start the kernel and 
    *stop it so the switch is complete.
     */
    public static void switchProcess() throws InterruptedException {
        list.clear();
        currentCall = currentType.SwitchProcess;
        kernel.start();
        kernel.getRunning().stop();
    }
    //sets currentcall to sleep and the seconds are set
    public static void sleep(int milliseconds) throws InterruptedException{
        list.clear();
        currentCall = currentType.Sleep;
        list.add(milliseconds);
        kernel.start();
        kernel.getRunning().stop();
        
    }
    //sets currentcall to exit
    public static void exit() throws InterruptedException{
        list.clear();
        currentCall = currentType.Exit;
        kernel.start();
        kernel.getRunning().stop();
        
    }
    //sets currentcall to open
    public static void open(String s) throws InterruptedException{
        list.clear();
        currentCall = currentType.Open;
        list.add(s);
        kernel.start();
        kernel.getRunning().stop();
        
    }
    //sets currentcall to close
    public static void close(int id) throws InterruptedException{
        list.clear();
        currentCall = currentType.Close;
        list.add(id);
        kernel.start();
        kernel.getRunning().stop();
        
    }
    //sets currentcall to read
    public static void read(int id, int size) throws InterruptedException{
        list.clear();
        currentCall = currentType.Read;
        list.add(id);
        list.add(size);
        kernel.start();
        kernel.getRunning().stop();
        
    }
    //sets currentcall to write
    public static void write(int id, byte[] data) throws InterruptedException{
        list.clear();
        currentCall = currentType.Write;
        list.add(id);
        list.add(data);
        kernel.start();
        kernel.getRunning().stop();
        
    } 
    //sets currentcall to seek
    public static void seek(int id, int to) throws InterruptedException{
        list.clear();
        currentCall = currentType.Seek;
        list.add(id);
        list.add(to);
        kernel.start();
        kernel.getRunning().stop();
        
    }
    //sets currentcall to getPid, returns the pid
    public static int getPid() throws InterruptedException{
        list.clear();
        currentCall = currentType.getPid;
        kernel.start();
        kernel.getRunning().stop();
        return (int)returnval;
    }
    //sets currentcall to getPidByName, returns the pid with accociated name
    public static int getPidByName(String name) throws InterruptedException{
        list.clear();
        currentCall = currentType.getPidByName;
        list.add(name);
        kernel.start();
        kernel.getRunning().stop();
        return (int)returnval;
    }
    //sets currentcall to sendMessage
    public static void sendMessage(kernelMessage km) throws InterruptedException{
        list.clear();
        currentCall = currentType.sendMessage;
        list.add(km);
        kernel.start();
        kernel.getRunning().stop();
        
    }
    //sets currentcall to waitForMessage, returns the message
    public static kernelMessage waitForMessage() throws InterruptedException{
        list.clear();
        currentCall = currentType.waitForMessage;
        kernel.start();
        kernel.getRunning().stop();
        return (kernelMessage) returnval;
    }
    /*
    * startUp does create process on first idle, then init
     */
    public static void startUp(UserLandProcess init) throws InterruptedException {
        IdleProcess idle = new IdleProcess();
        kernel = new Kernel();
        createProcess(init);
        createProcess(idle); 
    }
   
    

}
