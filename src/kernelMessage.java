public class kernelMessage {
    int senderPid;
    int targetPid;
    int message;
    byte[] data;
    kernelMessage kmessage;
    //constructor of hernel Message
    public kernelMessage(int senderPid, int targetPid, int message, byte[] data){
        this.senderPid = senderPid;
        this.targetPid = targetPid;
        this.message = message;
        this.data = data;
    }
    //copy constructor
    public kernelMessage(kernelMessage kM){
        this.targetPid = kM.targetPid;
        this.message = kM.message;
        this.data = kM.data;
        kmessage = kM;
    }
    public String toString(){
        return "";
    }


}
