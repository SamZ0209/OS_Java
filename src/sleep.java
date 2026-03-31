public class sleep extends UserLandProcess{
    public void main() {
        while(true){
            System.out.println("sleep");
           
            try {
                OS.sleep(50);
                cooperate();
                Thread.sleep(50);
            } catch (InterruptedException e) {
            }
        }
    }
    
}
