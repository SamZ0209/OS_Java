public class IdleProcess extends UserLandProcess {
   //idle cooperates and then sleeps
    @Override
    public void main() {
        while (true){ 
           
            try {
                cooperate();
                Thread.sleep(50);
            } catch (InterruptedException e) {
            }
        }
    }

}