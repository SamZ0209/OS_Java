import java.util.LinkedList;
public class PCB {
    static int nextPid = 0;
    static int pid = 0;
    UserLandProcess ulp;
    int counter = 0;
    OS.priority priority;
    long wakeyTime = 0;
    String name;
    int[] ids = new int[10]; //new array of ids which are the devices id
    LinkedList<kernelMessage> messageQueue = new LinkedList<kernelMessage>();
    // sets pid
    public PCB(UserLandProcess up, OS.priority prior){   
        ulp = up;
        name = up.getClass().getSimpleName();
        priority = prior;
        pid = pid++;
        wakeyTime = 0;
        for(int i = 0; i < ids.length; i++){
           ids[i] = -1;
        }
    }
    //calls userlandprocess’ stop. Loops with Thread.sleep() until ulp.isStopped() is true.
    public void stop() throws InterruptedException{
        ulp.stop();
        while(!ulp.isStopped()){
            Thread.sleep(10);
        }
    }
    //calls userlandprocess’ isDone()
    public boolean isDone(){
        return ulp.isDone();
    }
    //calls userlandprocess’ start()
    public void start(){
        ulp.start();
    }
    public int getPid(){
        return pid;
    }
    //this demotes the priorities
    public void demote(){
       
        if( priority.equals(OS.prior.Real_time)){
            priority = OS.prior.Interactive;
        }else if (OS.prior.equals(OS.prior.Interactive)) {
            priority = OS.prior.Background;
        }
    }
   

}
