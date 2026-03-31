
public class Init extends UserLandProcess {
    //sets up the userland processes realtime, interactive, background, and sleep

    @Override
    public void main() {
        try {
            // OS.createProcess(new real_time(), OS.priority.Real_time);
            
            // OS.createProcess(new interactive(), OS.priority.Interactive);

            // OS.createProcess(new background(), OS.priority.Background);

            // OS.createProcess(new sleep(), OS.priority.Real_time);
            OS.createProcess(new Ping());
            OS.createProcess(new Pong());
            
            
        } catch (InterruptedException e) {

        }
    }

}
