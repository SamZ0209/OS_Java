public class real_time extends UserLandProcess{
    public void main() {
        int i = 0;
        while(true){
            System.out.println("realTime");
            try {
                
                OS.open("file say");
                byte[] b = {10, 15, 20, 25, 30, 35, 40, 45, 50};
                OS.write(0, b);
                OS.read(0, 10);
                OS.seek(0, 2);
                System.out.println("file number " + i);
                i++;
                cooperate();
                Thread.sleep(50);
            } catch (InterruptedException e) {
            }
        }
    }
}
