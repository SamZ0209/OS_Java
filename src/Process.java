import java.util.concurrent.Semaphore;

abstract class Process implements Runnable{
    public Boolean expired = false;
    private Semaphore sem = new Semaphore(0);
    private Thread thread = new Thread(this);
    
    //starts the thread
    public Process() {
    	thread.start();
    }
    
    //sets the boolean indicating that this process’ quantum has expired
    public void requestStop(){
        expired = true;
    }
     
    //will represent the main of our “program”
    public abstract void main();
     
    //indicates if the semaphore is 0
    public boolean isStopped(){
        return !sem.hasQueuedThreads();
    } 
    
    //true when the Java thread is not alive
    public boolean isDone(){
        return !thread.isAlive();
    } 
    
    //releases (increments) the semaphore, allowing this thread to run
    public void start(){
        sem.release();
    }
    
    //acquires (decrements) the semaphore, stopping this thread from running
    public void stop() throws InterruptedException{
        sem.acquire();
    }
    
    //acquire the semaphore, then call main
    public void run(){
        try {
            sem.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        main();
    } 

    //if the boolean is true, set the boolean to false and call OS.switchProcess()
    public void cooperate() throws InterruptedException{
       
        if(expired){
            expired = false;   
           OS.switchProcess();
        }
       
    } 
    


}