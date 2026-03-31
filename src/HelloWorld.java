public class HelloWorld extends UserLandProcess{
    //prints hello world and then calls cooperate and sleeps the thread so GoodBye world can be printed
    @Override
    public void main() {
        while(true){
            System.out.println("Hello World");
            try {
                cooperate();
                Thread.sleep(50);
            } catch (InterruptedException e) {
            }
        }
    }
    }
