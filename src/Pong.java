public class Pong extends UserLandProcess{

    @Override
    public void main() {
        kernelMessage km = null;
        try {
            int i = 0;
         while (true){ 
           
           byte[] data = new byte[5];
                if(i == 0){
                    System.out.println("I am Pong, ping = " + OS.getPidByName("Ping"));
                }else{
                    System.out.println("Pong from " + OS.getPid() + " to " + OS.getPidByName("Ping")  + " what " + i);
                }
                
                km = new kernelMessage( OS.getPid(), OS.getPidByName("Ping"), 5, data);
                OS.sendMessage(km);
                km = OS.waitForMessage();
                
                
                cooperate();
                
                Thread.sleep(50);
            i++;
           
        }
    } catch (InterruptedException e) {
    }
       
    }
    
}
