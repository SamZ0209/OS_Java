public class Ping extends UserLandProcess{

    @Override
    public void main() {
        kernelMessage km = null;
        try {
           
            int i = 0;
         while (true){ 
           
           byte[] data = new byte[5];
         
                if(i == 0){
                    System.out.println("I am Ping, pong = " + OS.getPidByName("Pong")); 
                }else{
                    System.out.println("Ping from " + OS.getPid() + " to " + OS.getPidByName("Pong") + " what " + i);
                }
                
                km = new kernelMessage( OS.getPid(), OS.getPidByName("Pong"), 5, data);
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
