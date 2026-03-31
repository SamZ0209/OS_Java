import java.io.FileNotFoundException;
import javax.swing.plaf.basic.BasicInternalFrameTitlePane;

public class VFS implements Device{
    Device[] devices = new Device[10];
    int[] VFSid = new int[100];
    /*
     * open splits the inputted string. if the string is file, we make a new fakefilesystem at the first empty
     * entry in devices. we also set the VFSid at the same index as the first empty device is not null to the 
     * same device.open while passing in the name of the file. we return the index that the first empty device is
     * 
     * random does the same thing except we check for the word random and we make a new random device instead of
     * a new fakefilesystem
     */
    @Override
    public int open(String s) throws FileNotFoundException {
        
        int rint = 0;
        String[] arrs = s.split("\\s+");
        
        if(arrs[0].equals("file")){
           
            for(int i = 0; i < devices.length; i++){
                
                if(devices[i] == null){
                    
                    devices[i] = new FakeFileSystem();
                   
                  
                    int opened = devices[i].open(arrs[1]);
                    
                    VFSid[(i*10)+opened] = opened;
                    rint = i;
                   
                    break;
                }else if( ((FakeFileSystem) devices[i]).names[i].equals(arrs[1])){
                   
                    int opened = devices[i].open(arrs[1]);
                    VFSid[(i*10)+opened] = opened;
                  
                    break;
                }

            }
        }else if(arrs[0].equals("random")){
            for(int i = 0; i < devices.length; i++){
                if(devices[i] == null){
                    devices[i] = new RandomDevice();
                   
                    int opened = devices[i].open(arrs[1]);
                    VFSid[(i*10)+opened] = opened;
                    rint = i;
                    break;
                }else{
                    int opened = devices[i].open(arrs[1]);
                    VFSid[(i*10)+opened] = opened;
                }
            }

        }
      
       return rint;
    }
    //close closes the divice at index id with the index of the VFSids
    @Override
    public void close(int id) {
        devices[id].close(VFSid[id*10]);
      
    }
    //read makes a new array of bytes with the size of the passed in size we then read at
    //device index id and pass in VFSid at index id with the the size of the array of bytes. we return the array of bytes
    @Override
    public byte[] read(int id, int size) {
        byte[] b = new byte[size];
        devices[id].read(VFSid[id*10], b.length);
        return b;
    }
    //we seek using the device at index id and seek from VFSid at index id to int to
    @Override
    public void seek(int id, int to) {
        devices[id].seek(VFSid[id*10], to);
      
    }
    //we wrote using the device at index id and write to VFSid at index id using the passed in array of bytes
    //we return the size of the array of bytes
    @Override
    public int write(int id, byte[] data) {
       
        devices[id].write(VFSid[id*10], data);
        return data.length;
    
    }
}
