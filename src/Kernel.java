import java.io.FileNotFoundException;

public class Kernel extends Process implements Device{
    public Scheduler scheduler;
    public VFS vfs;
    public Kernel(){
      super();
      scheduler = new Scheduler();
      vfs = new VFS();

    }
    /*
     * If OS.currentCall is switch process we call switch process in scheduler. If it is create process, 
     * we set the OS's return val the create process in scheduler and put in the first item 
     * in the list. We then start the currenly running in schduler and stop the kernel.
     * includes sleep and exit
     * 
     * I add Open, close, seek, read and write and I go the method while filling in the arguments
     */
    @Override
    public void main() {
      scheduler.setKernel();
      while(true){
        switch(OS.currentCall){
           case SwitchProcess: 
           scheduler.SwitchProcess();
           break;
           case CreateProcess:
           OS.returnval = scheduler.CreateProcess((UserLandProcess)OS.list.get(0), (OS.priority)OS.list.get(1));
           break;
           case Sleep:
           scheduler.Sleep((int)OS.list.get(0));
           break;
           case Exit:
           scheduler.exit();
           break;
           case Open:
            try {
              open((String)OS.list.get(0));
            } catch (FileNotFoundException e) {
              // TODO Auto-generated catch block
              e.printStackTrace();
            }
           break;
           case Close:
           close((int)OS.list.get(0));
           break;
           case Read:
           read((int)OS.list.get(0), (int)OS.list.get(1));
           break;
           case Write:
           write((int)OS.list.get(0), (byte[])OS.list.get(1));
           break;
           case Seek:
           seek((int)OS.list.get(0), (int)OS.list.get(1));
           break;
           case getPid:
           OS.returnval = scheduler.getPid();
           break;
           case getPidByName:
           OS.returnval = scheduler.getPidByName((String)OS.list.get(0));
           break;
           case sendMessage:
           scheduler.sendMessage((kernelMessage)OS.list.get(0));
           break;
           case waitForMessage:
           OS.returnval = scheduler.waitForMessage();
           break;
           default:
           break;
        }
       
        scheduler.currentlyRunning.start();
        try {
            this.stop();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
      }
       
    }
    //gets the currently running in scheduler
    public PCB getRunning(){
      return scheduler.currentlyRunning;
    }

    /*
     * open checks to see which array entry in currentlyRunnings array called ids is empty. I then check if I could open the 
     * string in vfs and if I could, I take the return the int of the entry that the currentlyrunning array isn't empty. I also
     * set the vfs.open's return value to the entry value. If i couldn't do any of this, I return -1
     */
    @Override
    public int open(String s) throws FileNotFoundException {
      
      for(int i = 0; i < scheduler.getCurrentlyRunning().ids.length; i++){
        if (scheduler.getCurrentlyRunning().ids[i] == -1) {
         
           int check = vfs.open(s);
           if(check == -1){
           
            break;
           }else{
          
            scheduler.currentlyRunning.ids[i] = check;
          
            return i;
          }
        }
      }
      //scheduler.getCurrentlyRunning();
      
      return -1;
      
    }
    //close would try to pass in the array entry at id from currentlyrunning's array into vfs.close.
    //we then set that array entry to -1
    @Override
    public void close(int id) {
     vfs.close(scheduler.getCurrentlyRunning().ids[id]);
     scheduler.getCurrentlyRunning().ids[id] = -1;
    
    }
    //we return the vfs.read and we are reading id at the currently runnings array entry at id and passing in the size
    @Override
    public byte[] read(int id, int size) {
      
     
      return vfs.read(scheduler.getCurrentlyRunning().ids[id], size);
    }
    //seek does the same as read except we only call vfs.seek and pass in to into vfs.seek
    @Override
    public void seek(int id, int to) {
      vfs.seek(scheduler.getCurrentlyRunning().ids[id], to);
    
    }
    //we return the vfs.write and we are writing id at the currently runnings array entry at id and passing in the array of bytes data
    @Override
    public int write(int id, byte[] data) {
      
      return vfs.write(scheduler.getCurrentlyRunning().ids[id], data);
    }
    //get pid returns the currently runnings pid via scheduler
    public int getPid(){
      return scheduler.getPid();
    }
    //getpidbyname returns the pid that is accosiated with the name
    public int getPidByName(String name){
      return scheduler.getPidByName(name);
    }
    //send message sends the message
    public void sendMessage(kernelMessage km){
      scheduler.sendMessage(km);
    }
    //waitformessage waits for the message that returns kernel message
    public kernelMessage waitForMessage(){
      return scheduler.waitForMessage();
    }
    
 


}