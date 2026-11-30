import java.util.*;
public class PasswordVerify {
    public static void main(String[] args) {
        String s;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your password : ");
        s = sc.nextLine();

        boolean hasUpLetter = false;
        boolean hasLoLetter = false;
        boolean hasOneDigit = false;
        boolean hasLength = false;

        int count = 0;
        for(int i=0;i<s.length();i++){
            count++;
            char ch = s.charAt(i);
            if(ch >= 'A' && ch <= 'Z'){
                hasUpLetter = true;
            }
            if(ch >= 'a' && ch <= 'z'){
                hasLoLetter = true;
            }
            if(ch >= '0' && ch <= '9'){
                hasOneDigit = true;
            }
        }
        if(count >= 8){
            hasLength = true;
        }

        if(hasLength && hasLoLetter && hasOneDigit && hasUpLetter){
            System.out.println("Strong Password !");
        }
        else{
            System.out.println("Weak PassWord !");
        }
        sc.close();
    }
}