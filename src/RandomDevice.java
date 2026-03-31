import java.util.Random;
public class RandomDevice implements Device{
   
    Random random = new Random();
    Random[] randomArray = new Random[10];
    /*
     * open makes there is a random array entry is null and makes sure the string passed into open is not empty.
     * if the string isn't empty, we set the null random array entry to a new random passing in s as a int into it.
     * if the string is empty, we just set the null random array entry to a new random. We return index which the random
     * array is null and return it. else we return 0;
     */
    @Override
    public int open(String s) {
        int rint = 0;
        for(int i = 0; i < randomArray.length; i++){
            if (randomArray[i] == null){
                if(s != null || !s.equals("")){
                    randomArray[i] = new Random(Integer.parseInt(s));
                    rint = i;
                    break;
                }
                randomArray[i] = new Random();
                rint = i;
                break;
            }
        }
        return rint;
    }
    //close turns the entry id of randomArray to null
    @Override
    public void close(int id) {
        randomArray[id] = null;
       
    }
    //we make a new array of bytes the size of size and do next bytes of random array at index id using the array of bytes.
    //we return the array of bytes
    @Override
    public byte[] read(int id, int size) {
        byte[] b = new byte[size];
        randomArray[id].nextBytes(b);
       
        return b;
       
    }
    //we pass id and to into read
    @Override
    public void seek(int id, int to) {
        read(id, to);
      
    }
    //write returns 0
    @Override
    public int write(int id, byte[] data) {
        return 0;
        
    }
    
}
