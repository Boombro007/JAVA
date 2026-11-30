import java.io.*;
import java.net.*;
import java.util.*;
public class VowelClient {
    public static void main(String[] args) throws IOException {
        Socket s = new Socket("localhost",5000);
        
        DataInputStream dis = new DataInputStream(s.getInputStream());
        DataOutputStream dos = new DataOutputStream(s.getOutputStream());
        Scanner sc = new Scanner(System.in);

        String str;
        System.out.println("Enter a string : ");
        str = sc.nextLine();

        int count = 0;

        dos.writeUTF(str);
        count = dis.readInt();

        System.out.println("Number of vowels : " + count);

        sc.close();
        s.close();
    }
}