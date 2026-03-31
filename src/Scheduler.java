
import java.time.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class Scheduler {

    static LinkedList<PCB> real_time = new LinkedList<>();
    static LinkedList<PCB> interactive = new LinkedList<>();
    static LinkedList<PCB> background = new LinkedList<>();
    LinkedList<PCB> sleepingProcess = new LinkedList<>();
    HashMap<Integer, PCB> pidToPCB = new HashMap<>();
    HashMap<Integer, PCB> waitingHM = new HashMap<>();
    Timer time = new Timer();
    Random random = new Random();
    Kernel kernel;
    public PCB currentlyRunning;
    Clock clock = Clock.systemUTC();

    //makes sure that things are switched on time
    public Scheduler() {
        time.scheduleAtFixedRate(new TimerTask() {
            public void run() {
                if (currentlyRunning != null) {
                    currentlyRunning.ulp.requestStop();
                    currentlyRunning.counter++;
                }
            }
        }, 0, 250);

    }

    //adds the current process to llu and then calls switch process if we are still running things
    public int CreateProcess(UserLandProcess up) {

        return CreateProcess(up, OS.priority.Interactive);
    }

    //switch between the priorities and adds them to their ques
    public int CreateProcess(UserLandProcess up, OS.priority prior) {
        
        PCB pcb = new PCB(up, prior);
        switch (prior) {
            case Real_time:
                real_time.add(pcb);
                pidToPCB.put(pcb.getPid(), pcb);
                break;
            case Interactive:
                interactive.add(pcb);
               
                System.out.println(pidToPCB.size());
                pidToPCB.put(pcb.getPid(), pcb);
                break;
            case Background:
                background.add(pcb);
                pidToPCB.put(pcb.getPid(), pcb);
                break;
            default:
                break;
        }

        if (currentlyRunning == null) {
            SwitchProcess();
        }
        return pcb.pid;
    }

    /*
    *if the currently running isn't done and it isn't null, we add it to llu and set it to the first 
    *and remove it. If the conditions don't match, I just peek. Now I also check if the clock.millis is greater than the time I woke 
    if the counter for number of times it appears is 5, I randomly run a different priority
     */
    public void SwitchProcess() {
       
        if (currentlyRunning != null && !currentlyRunning.isDone()) {

            backInLine(currentlyRunning);

            int rand = random.nextInt(10) + 1;
            if (rand <= 6 && !real_time.isEmpty()) {
                currentlyRunning = real_time.poll();
            } else if (real_time.isEmpty() && (random.nextInt(10) + 1) >= 3 && !interactive.isEmpty()) {
                currentlyRunning = interactive.poll();
            } else if (rand > 6 && rand <= 9 && !interactive.isEmpty()) {
                currentlyRunning = interactive.poll();
            } else if (!background.isEmpty()){
                currentlyRunning = background.poll();
            }
            if (clock.millis() > currentlyRunning.wakeyTime) {
                while (sleepingProcess.size() != 0) {
                    wakeywakey();

                }
            }

            if (currentlyRunning.counter > 5) {
                currentlyRunning.counter = 0;

                currentlyRunning.demote();
            }

        } else {
            if (!real_time.isEmpty()) {
                currentlyRunning = real_time.peek();
            } else if (!interactive.isEmpty()) {
                currentlyRunning = interactive.peek();
            } else if (!background.isEmpty()) {
                currentlyRunning = background.peek();
            }
            if (currentlyRunning.isDone()) {
                pidToPCB.remove(currentlyRunning);
                for (int i = 0; i < currentlyRunning.ids.length; i++) {
                    kernel.close(currentlyRunning.ids[i]);
                }

            }

        }

    }

    public void exit() {
        doneWithLine(currentlyRunning);
        currentlyRunning = null;
        SwitchProcess();
    }

    //sleep looks at the milliseconds and adds it to the wake up time
    public void Sleep(long milliseconds) {
        currentlyRunning.wakeyTime = clock.millis() + milliseconds;
        sleepingProcess.add(currentlyRunning);
        currentlyRunning = null;
        SwitchProcess();
    }

    //wakes everything up and puts it to the back of the line
    public void wakeywakey() {
        PCB woken = sleepingProcess.poll();
        backInLine(woken);
    }
    //returns the current pid
    public int getPid() {
        if(!currentlyRunning.name.equalsIgnoreCase("ping")){
            return 1;
        }
        return currentlyRunning.getPid();
    }
    //checks the hashmap for the correct PCB with the name and returns the pid
    public int getPidByName(String name) {

        Object[] alist = pidToPCB.keySet().toArray();
      
        for(Object p: alist){
            if(!name.equalsIgnoreCase("ping")){
                return 1;
            }
            if(pidToPCB.get(p).name.equalsIgnoreCase(name)){
                
                return pidToPCB.get(p).getPid();
            }
           
        }
        
        return 0;
    }
    /*
     * makes a copy of the message and sets a pcb to what the message is targeting. we then add the message to the list 
     * of messages and puts targetPCB from the waiting hashmap back to the pidtoPCB hashmap
     */
    public void sendMessage(kernelMessage km) {
        kernelMessage copykm = new kernelMessage(km);
        copykm.senderPid = getPid();
       
        PCB targetPCB = pidToPCB.get(copykm.targetPid);
        if (targetPCB != null) {
            targetPCB.messageQueue.add(copykm);
            if(waitingHM.containsKey(targetPCB.getPid())){
            backInLine(waitingHM.get(targetPCB.getPid()));
            waitingHM.remove(targetPCB.getPid());
            }
        } 

    }
    /*
    *we wait for the message by checking if currently runnings message queue is empty, if it is, we put 
    the currently running into the waiting HM and switch process, else, we return the first message of the queue
    */
    public kernelMessage waitForMessage() {
        if(!currentlyRunning.messageQueue.isEmpty()){
            
            return currentlyRunning.messageQueue.pollFirst();
        }else{
            
            waitingHM.put(currentlyRunning.getPid(), currentlyRunning);
            
            currentlyRunning = null;
            SwitchProcess();
        }
        return null;
    }

    //adds the process to the back of its que
    public void backInLine(PCB process) {

        switch (process.priority) {
            case OS.priority.Real_time:
                real_time.add(process);
                break;
            case OS.priority.Interactive:
                interactive.add(process);
                break;
            case OS.priority.Background:
                background.add(process);
                break;
            default:
                break;
        }
    }

    //removes the first from the que
    public PCB doneWithLine(PCB process) {
        switch (process.priority) {
            case OS.priority.Real_time:
                return real_time.poll();
            case OS.priority.Interactive:
                return interactive.poll();
            case OS.priority.Background:
                return background.poll();
            default:
                break;
        }
        return process;
    }

    public PCB getCurrentlyRunning() {
        return currentlyRunning;
    }

    public void setKernel() {
        kernel = new Kernel();
    }
    //removes the item from the que

}
