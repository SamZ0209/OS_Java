public class background extends UserLandProcess{
    public void main() {
        while(true){
            System.out.println("background");
            try {
                cooperate();
                Thread.sleep(50);
            } catch (InterruptedException e) {
            }
        }
    }
    
}
