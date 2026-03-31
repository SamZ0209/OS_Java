
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class FakeFileSystem implements Device{
    RandomAccessFile[] raf = new RandomAccessFile[10];
    String[] names = new String[10];
    //if the string is empty throw error, else I find an empty slot in the random access file array
    // and set a new random access file to it. I then return the index it is at.
    @Override
    public int open(String s) throws FileNotFoundException {
       
        if(s == null || s .equals("")){
            throw new UnsupportedOperationException("Unimplemented method 'open'");
        }
        if(names[0] == null){
            for(int i = 0; i < names.length; i++){
                names[i] = "";
            }
        }
        int rint = 0;
        for(int i  = 0; i < raf.length; i++){
           
            if(names[i].equals(s)){
              
                return i;
            }
            if(raf[i] == null){
                //System.out.println(i + " iiiiiiiiiiiiiiiiiii");
                raf[i] = new RandomAccessFile(s, "rw");
                //System.out.println(raf[i] + " 1560439587ruoifhgtbtwh349rpufigthvbo3y4r9qhpuefigbvhu");
                names[i] = s;
                rint = i;
                break;
            }
        }
        
        return rint;
    }
    //sets the random access file at the id to null
    @Override
    public void close(int id) {
      try {
        raf[id].close();
       
        names[id] = "";
    } catch (IOException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
    }
       
     
    }
    //I set an array of bytes to the size of the inputted size. I then read from raf at id up to byte b's length
    //return the array of bytes.
    @Override
    public byte[] read(int id, int size) {
        byte[] b = new byte[size];
        try {
            raf[id].read(b);
        } catch (IOException e) {
           
            e.printStackTrace();
        }
       return b;
    }
//seek seeks from raf at index id up to to
    @Override
    public void seek(int id, int to) {
        try {

            raf[id].seek(to);
        } catch (IOException e) {
           
            e.printStackTrace();
        }
       
     
    }

    //I write into raf at index id the bytes array called data.
    @Override
    public int write(int id, byte[] data) {
        try {
            
           
            raf[id].write(data);
            //System.out.println(raf[id] + " 1407916");
            
        } catch (IOException e) {
          
            e.printStackTrace();
        }
        return 0;
       
    }
    
}
