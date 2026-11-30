import java.io.*;
import java.net.*;
public class VowelServer {
    public static  void main(String[] args) throws IOException {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server Waiting to connect ...");
        Socket s = ss.accept();
        System.out.println("Client Connected !");

        DataInputStream dis = new DataInputStream(s.getInputStream());
        DataOutputStream dos = new DataOutputStream(s.getOutputStream());

        String str = dis.readUTF();
        str = str.toLowerCase();
        int count = 0;

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch =='i' || ch == 'o' || ch == 'u'){
                count++;
            }
        }

        dos.writeInt(count);
        dos.flush();
        ss.close();
    }
}