public class GoodbyeWorld extends UserLandProcess{
    //prints GoodBye world and then calls cooperate and sleeps the thread so hello world can be
    @Override
    public void main() {

        while(true){
            System.out.println("Goodbye World");
            try {
                cooperate();
                Thread.sleep(50);
            } catch (InterruptedException e) {
            }
        }
       
    }

}

