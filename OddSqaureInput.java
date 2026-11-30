import java.io.*;
public class OddSqaureInput {
    public static void main(String[] args) throws IOException{
        FileWriter fw = new FileWriter("SqaureNum.txt");
        for(int i=1;i<=10;i++){
            if(i%2 != 0){
                fw.write(""+i*i+" ");
            }
        }       
        fw.close();
    }
}