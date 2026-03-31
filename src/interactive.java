public class interactive extends UserLandProcess{
    public void main() {
        while(true){
            System.out.println("interactive");
            try {
                cooperate();
                Thread.sleep(50);
            } catch (InterruptedException e) {
            }
        }
    }
    
}
