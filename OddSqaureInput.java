import java.io.*;
import java.util.*;
public class OddSqaureInput {
    public static void main(String[] args) throws IOException{

        Scanner sc = new Scanner(new File("data.txt"));
        FileWriter fw = new FileWriter("SqaureNum.txt");

        while(sc.hasNextInt()){
            int i = sc.nextInt();
            if(i%2 != 0){
                fw.write(""+i*i+" ");
            }
        }       
        System.out.println("Process Completed !");
        fw.close();
        sc.close();
    }
}