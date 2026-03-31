public class Open extends UserLandProcess{
    public void main() {
        while(true){
            System.out.println("Open");
            try {
                cooperate();
                Thread.sleep(50);
            } catch (InterruptedException e) {
            }
        }
    }
    
}
